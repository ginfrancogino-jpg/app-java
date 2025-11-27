// Minimal client for index.html to wire chat area (reuse chat.js logic if available)
document.addEventListener('DOMContentLoaded', function () {
    // If chat elements exist on the index page, try to reuse the same global functions
    if (typeof SockJS === 'undefined' || typeof Stomp === 'undefined') {
        // Nothing to do if SockJS/STOMP are not loaded on index page
        return;
    }

    var socket = new SockJS('/chat');
    var stompClient = Stomp.over(socket);

    stompClient.connect({}, function () {
        stompClient.subscribe('/topic/messages', function (message) {
            var msg = JSON.parse(message.body);
            var messagesDiv = document.getElementById('messages');
            if (!messagesDiv) return;
            var el = document.createElement('div');
            el.textContent = msg.sender + ': ' + msg.content;
            messagesDiv.appendChild(el);
        });
    });

    var sendBtn = document.getElementById('send-button');
    if (sendBtn) {
        sendBtn.addEventListener('click', function () {
            var input = document.getElementById('message-input');
            var text = input.value.trim();
            if (!text) return;
            stompClient.send('/app/sendMessage', {}, JSON.stringify({ sender: 'Anonymous', content: text }));
            input.value = '';
        });
    }
});

// Simple SockJS + STOMP chat client for chat.html
document.addEventListener('DOMContentLoaded', function () {
    var socket = new SockJS('/chat');
    var stompClient = Stomp.over(socket);

    function connect() {
        stompClient.connect({}, function (frame) {
            console.log('Connected: ' + frame);
            stompClient.subscribe('/topic/messages', function (message) {
                var msg = JSON.parse(message.body);
                addMessage(msg);
            });
        });
    }

    function sendMessage() {
        var input = document.getElementById('messageInput');
        var text = input.value.trim();
        if (!text) return;
        var payload = { sender: 'Anonymous', content: text };
        stompClient.send('/app/sendMessage', {}, JSON.stringify(payload));
        input.value = '';
    }

    function addMessage(msg) {
        var container = document.getElementById('messages');
        var el = document.createElement('div');
        var time = msg.timestamp ? (' [' + msg.timestamp + ']') : '';
        el.textContent = msg.sender + ': ' + msg.content + time;
        container.appendChild(el);
        container.scrollTop = container.scrollHeight;
    }

    document.getElementById('sendMessage').addEventListener('click', sendMessage);
    document.getElementById('messageInput').addEventListener('keypress', function (e) {
        if (e.key === 'Enter') sendMessage();
    });

    connect();
});

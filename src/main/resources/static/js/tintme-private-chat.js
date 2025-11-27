var socket = null;
var stompClient = null;

function connectPrivate(roomId) {
    socket = new SockJS('/chat');
    stompClient = Stomp.over(socket);
    stompClient.connect({}, function (frame) {
        stompClient.subscribe('/topic/private/' + roomId, function (message) {
            var payload = JSON.parse(message.body);
            appendMessage(payload);
        });
    });
}

function appendMessage(msg) {
    var container = document.getElementById('messages');
    var el = document.createElement('div');
    var time = msg.timestamp ? (' [' + msg.timestamp + ']') : '';
    el.textContent = msg.sender + time + ': ' + msg.content;
    container.appendChild(el);
    container.scrollTop = container.scrollHeight;
}

document.addEventListener('DOMContentLoaded', function () {
    if (typeof ROOM_ID !== 'undefined') {
        connectPrivate(ROOM_ID);
    }

    var sendBtn = document.getElementById('sendBtn');
    if (sendBtn) {
        sendBtn.addEventListener('click', function () {
            var sender = document.getElementById('sender').value || 'Anonimo';
            var content = document.getElementById('message').value;
            if (!content) return;
            var payload = {sender: sender, content: content};
            stompClient.send('/app/private/' + ROOM_ID + '/send', {}, JSON.stringify(payload));
            document.getElementById('message').value = '';
        });
    }
});

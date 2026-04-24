import { useState } from "react";

function MessageInput({ sendMessage }) {
  const [text, setText] = useState("");

  return (
    <div className="input-area">
      <input
        value={text}
        onChange={(e) => setText(e.target.value)}
        placeholder="Type message..."
      />
      <button onClick={() => {
        sendMessage(text);
        setText("");
      }}>
        Send
      </button>
    </div>
  );
}

export default MessageInput;
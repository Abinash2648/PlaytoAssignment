export default function CommentThread({ comments }) {
  return (
    <div>
      <h4 className="font-semibold">Comments:</h4>

      {(!comments || comments.length === 0) && (
        <p className="text-gray-400">No comments yet.</p>
      )}

      {comments?.map(comment => (
        <div key={comment.id} className="ml-2 mt-2">
          <p className="bg-gray-700 p-2 rounded text-white">
            💬 <span className="font-semibold">
              {comment.author?.username || "Anonymous"}:
            </span>{" "}
            {comment.content}
          </p>

          {comment.replies &&
            comment.replies.map(reply => (
              <p
                key={reply.id}
                className="ml-6 mt-1 bg-gray-600 p-2 rounded text-white"
              >
                ↳ <span className="font-semibold">
                  {reply.author?.username || "Anonymous"}:
                </span>{" "}
                {reply.content}
              </p>
            ))}
        </div>
      ))}
    </div>
  );
}


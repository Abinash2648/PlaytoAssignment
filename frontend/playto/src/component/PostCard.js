import { useState } from "react";
import { likePost } from "../Api/api";
import CommentThread from "./CommentThread";

export default function PostCard({ post }) {
  const [likes, setLikes] = useState(post.likeCount || 0);

  const handleLike = () => {
    likePost(1, post.id)   // 1 = hardcoded user for now
      .then(() => setLikes(likes + 5))
      .catch(err => console.error("Like failed:", err));
  };
  

  return (
    <div className="bg-gray-800 p-4 rounded-lg shadow text-white">
      <h3 className="font-bold">{post.author.username}</h3>
      <p className="mt-2">{post.content}</p>

      <button
        className="mt-3 bg-blue-500 px-3 py-1 rounded"
        onClick={handleLike}
      >
        👍 Like ( +5 Karma ) — {likes}
      </button>

      <div className="mt-4 border-t border-gray-700 pt-2">
        <CommentThread comments={post.comments || []} />
      </div>
    </div>
  );
}

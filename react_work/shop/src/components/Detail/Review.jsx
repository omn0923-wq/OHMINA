import { useState } from "react";
import { Button, Form } from "react-bootstrap";

export default function Review({ review, addReview }) {
  const [showReviewForm, setShowReviewForm] = useState(false);
  const [newTitle, setNewTitle] = useState("");
  const [newContent, setNewContent] = useState("");
  const [newRating, setNewRating] = useState(0);

  const handleSubmitReview = () => {
    if (newTitle.trim() == "" || newContent.trim() == "") {
      alert("제목과 내용은 반드시 입력하셔야 합니다.");
      return;
    }
    // 백엔드 쪽으로 데이터 전송용으로 만들 때 이 구조로 사용
    const newReview = {
      title: newTitle,
      review: newContent,
      point: newRating,
    };

    // 부모의 리뷰 추가 함수를 이용해서 처리
    addReview(newReview);

    // 입력 처리 완료 후 스테이트 초기화 작업
    setNewTitle("");
    setNewContent("");
    setNewRating(0);
    setShowReviewForm(false);
    alert("리뷰가 등록되었습니다.");
  };

  return (
    <div className="mt-3">
      {/* 리뷰 작성하기 링크 시작 */}
      <div className="mt-2">
        <Button
          variant="link"
          className="p-0 text-decoration-none"
          onClick={() => {
            setShowReviewForm(!showReviewForm);
          }}
        >
          {showReviewForm ? "취소" : "리뷰 작성하기"}
        </Button>
      </div>
      {/* 리뷰 작성하기 링크 끝 */}
      {/* 리뷰 작성 폼 */}
      {showReviewForm && (
        <div className="border p-3 mb-4 bg-light rounded">
          <Form>
            <div className="mb-2">
              <label>평점: </label>
              {[1, 2, 3, 4, 5].map((num) => (
                <span
                  key={num}
                  className={`ms-1 ${num <= newRating ? "text-warning" : "text-muted"}`}
                  style={{ cursor: "pointer", fontSize: "1.2rem" }}
                  onClick={() => setNewRating(num)}
                >
                  {num <= newRating ? "★" : "☆"}
                </span>
              ))}
            </div>
            <Form.Control
              type="text"
              placeholder="리뷰 제목"
              value={newTitle}
              onChange={(e) => setNewTitle(e.target.value)}
              className="mb-2"
            />
            <Form.Control
              as="textarea"
              rows={3}
              placeholder="리뷰 내용"
              value={newContent}
              onChange={(e) => setNewContent(e.target.value)}
              className="mb-2"
            />
            <Button variant="primary" size="sm" onClick={handleSubmitReview}>
              등록
            </Button>
          </Form>
        </div>
      )}

      {/* 리뷰 뿌려주는 영역 시작 */}
      {review.map((re, index) => {
        return (
          <div key={index} className="mb-4">
            <div className="mb-2">
              <span className="text-warning fs-5">
                {"★".repeat(re.point)}
                {"☆".repeat(5 - re.point)}
              </span>
              <small className="text-secondary ms-2">({re.point}/5)</small>
            </div>
            <h6 className="fw-bold text-primary mb-2">{re.title}</h6>
            <p className="text-dark mb-3">{re.review}</p>
            <hr className="text-muted" />
          </div>
        );
      })}
      {/* 리뷰 뿌려주는 영역 끝 */}
    </div>
  );
}

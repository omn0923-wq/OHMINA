// Component
// props: 부모가 자식에게 전달해 주는 변수
function Modal({ title, createDates, details, currentIndex }) {
  return (
    <>
      <div className="modal">
        <h4>{title[currentIndex]}</h4>
        <p>{createDates[currentIndex]}</p>
        <p>{details[currentIndex]}</p>
      </div>
    </>
  );
}

export default Modal;

import React from "react";

function Discount() {
  return (
    <div className="alert alert-warning">2초 이내에 구매 시 대박 할인해요~</div>
  );
}
// 부모 스테이트와 직접적 연관이 없는 경우 재랜던링 금지.
export default React.memo(Discount);

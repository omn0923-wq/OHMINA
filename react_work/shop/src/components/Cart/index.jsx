import { Table } from "react-bootstrap";
// import userStore from "../../store/user-store";
import cartStore from "../../store/cartStore";

function Cart() {
  // const { productName, productStock } = userStore();
  const { cartData, addItem, plusCount, minusCount, removeItem } = cartStore();
  console.log(cartData);
  // console.log(productStock);
  return (
    <div>
      <Table>
        <thead>
          <tr>
            <th>#</th>
            <th>상품명</th>
            <th>수량</th>
            <th>변경하기</th>
          </tr>
        </thead>
        <tbody>
          {cartData.map((item, index) => {
            return (
              <tr key={index}>
                <td>{item.id}</td>
                <td>{item.title}</td>
                <td>{item.count}</td>
                <td>
                  <div style={{ display: "flex", gap: "6px" }}>
                    <button
                      className="btn btn-sm btn-success"
                      onClick={() => plusCount(item.id)}
                    >
                      +
                    </button>
                    <button
                      className="btn btn-sm btn-warning"
                      onClick={() => minusCount(item.id)}
                    >
                      -
                    </button>
                    <button
                      className="btn btn-sm btn-danger"
                      onClick={() => removeItem(item.id)}
                    >
                      삭제
                    </button>
                  </div>
                </td>
              </tr>
            );
          })}
        </tbody>
      </Table>
    </div>
  );
}

export default Cart;

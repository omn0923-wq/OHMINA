import { useNavigate } from "react-router-dom";

function Product(props) {
  // 이미지를 클릭했을 때 /detail/3 이동하도록 navigator
  const navigate = useNavigate();

  // 이미지의 url 자동으로 생성해서 처리.
  let imageIndex = props.index + 1;
  const imageUrl = `https://zzzmini.github.io/images/shoes${imageIndex}.jpg`;
  return (
    <>
      <img
        onClick={() => {
          navigate(`/detail/${props.index}`);
        }}
        src={imageUrl}
        width="80%"
      />
      <h4>{props.shoes.title}</h4>
      <p>{props.shoes.content}</p>
    </>
  );
}

export default Product;

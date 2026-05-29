import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import Discount from "../Discount";
import TabContent from "./TabContent";
import Nav from "react-bootstrap/Nav";
import axios from "axios";

function Detail({ product }) {
  // PathVariable 값을 받는다.
  const navigate = useNavigate();
  let { id } = useParams(); // 얘는 항상 문자
  let currentId = Number(id); // 숫자로 변환

  // 할 일 창 보여주는 여부를 갖는 state
  let [showAlert, setShowAlert] = useState(true);

  // 리뷰 작업 시작
  // 리뷰는 빈 배열로 초기화
  let [review, setReview] = useState([]);

  // 리뷰 페이지에서 호출할 함수
  const addReview = (newReviewData) => {
    // 전체 리뷰 구조 오브젝트 생성
    const reviewToAdd = {
      reviewId: review.length + 1,
      productId: currentId,
      ...newReviewData,
    };
    // 기존 리뷰 배열의 맨 앞에 새 리뷰로 추가
    setReview([reviewToAdd, ...review]);
  };

  // 페이지가 처음 로딩될 때만 실행
  useEffect(() => {
    const fetchData = async () => {
      try {
        const reviewData = await axios.get(
          "https://zzzmini.github.io/js/shoesReview.json",
        );
        // console.log(reviewData.data)
        // 선택된 신발의 id에 해당하는 리뷰만 필터
        const filterData = reviewData.data.filter(
          (item) => item.productId === currentId,
        );

        console.log(filterData);

        // 스테이트에 저장
        setReview(filterData);
      } catch (error) {
        console.log("Error : ", error);
      }
    };
    // 위 함수를 호출
    fetchData();
  }, []);

  // 평점 구하기
  const avgRating =
    review.length > 0
      ? Math.round(
          review.reduce((sum, item) => sum + item.point, 0) / review.length,
        )
      : 0;

  // 리뷰 작업 끝

  // 상세 페이지가 열리면 할인 알람을 띄운다.
  // 2초 후에 사라지게 한다.
  // 상세 페이지가 닫히면 타이머를 회수한다.
  useEffect(() => {
    // 타이머 생성 (2초 후에 사라지게)
    const saleTimer = setTimeout(() => {
      setShowAlert(false);
    }, 2000);
    return () => {
      // 타이머 회수
      clearTimeout(saleTimer);
    };
  }, []);

  let [count, setCount] = useState(0);
  let [page, setPage] = useState(0);
  // 1. 화면에 재랜더링 될 때마다
  useEffect(() => {
    console.log("화면 랜더링 될 때마다 useEffect 실행됨.");
  });

  // 2. 딱 1번 실행됨.
  useEffect(() => {
    console.log("얘는 딱 1번 실행 됨.");
  }, []);

  // 3. page가 바뀔 때만 실행
  useEffect(() => {
    console.log("page 버튼이 눌림");
  }, [page]);

  // 4. cleanup 처리
  useEffect(() => {
    console.log("Detail 컴포넌트가 Mount 됨.");
    return () => {
      console.log("Detail 컴포넌트가 사라짐.");
    };
  }, []);

  // 받아온 id가 실제 데이터에 있는지 확인
  // let shoes = product[currentId]; // 선택된 상품으로 선택
  let shoes = product.find(function (x) {
    return x.id === currentId;
  });

  if (shoes == null) {
    alert("찾는 상품이 없어요.");
    navigate(-1); // history.back()
    return null; // 랜더링 더 이상 안 함.
  }

  let shoeImage = `https://zzzmini.github.io/images/shoes${currentId + 1}.jpg`;
  console.log("id = " + id);

  // 어떤 탭이 눌렸는지 확인하는 state
  let [tabState, setTabState] = useState(0);

  return (
    <div className="container">
      {/* Discount 창 나오는 곳 */}
      <div className="container mt-2">
        {/* {showAlert && <Discount />} */}
        {showAlert ? <Discount /> : null}
      </div>
      <div className="row">
        <div className="col-md-6">
          <img src={shoeImage} width="100%" />
        </div>
        <div className="col-md-6">
          <h4 className="pt-5">{shoes.title}</h4>
          <p>{shoes.content}</p>
          <p>{shoes.price.toLocaleString()}원</p>
          <button
            className="btn btn-danger"
            onClick={() => {
              setCount(count + 1);
            }}
          >
            주문 하기
          </button>
          {/* <button
            className="btn btn-danger"
            onClick={() => {
              setPage(page + 1);
            }}
          >
            Page 증가
          </button> */}
        </div>
      </div>
      {/* 상세 정보 탭 들어가는 곳 */}
      <Nav justify variant="tabs" activeKey={`link-${tabState}`}>
        <Nav.Item>
          <Nav.Link
            eventKey="link-0"
            onClick={() => {
              setTabState(0);
            }}
          >
            상세 정보
          </Nav.Link>
        </Nav.Item>
        <Nav.Item>
          <Nav.Link
            eventKey="link-1"
            onClick={() => {
              setTabState(1);
            }}
          >
            Size Guide
          </Nav.Link>
        </Nav.Item>
        <Nav.Item>
          <Nav.Link
            eventKey="link-2"
            onClick={() => {
              setTabState(2);
            }}
          >
            배송 정보
          </Nav.Link>
        </Nav.Item>
        <Nav.Item>
          <Nav.Link
            eventKey="link-2"
            onClick={() => {
              setTabState(3);
            }}
          >
            {`REVIEW(${review.length})`}
            {"★".repeat(avgRating)}
            {"☆".repeat(5 - avgRating)}
          </Nav.Link>
        </Nav.Item>
      </Nav>
      {/* 탭의 실제 내용이 출력되는 곳 */}
      <div className="mt-3">
        <TabContent
          tabState={tabState}
          id={currentId}
          review={review}
          addReview={addReview}
        />
      </div>
    </div>
  );
}
export default Detail;

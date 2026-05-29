import { Container, Row, Col, Button } from "react-bootstrap";
import Product from "../Product";
import axios from "axios";
import { useState } from "react";
import LoadingState from "./LoadingState";

function Main({ product, setProduct }) {
  // 데이터 가져오는 횟수 카운팅하는 스테이트
  let [loadingCount, setLoadingCount] = useState(0);
  // 로딩 중 여부를 확인하는 스테이트
  let [loadingState, setLoadingState] = useState(false);

  return (
    <>
      {/* 대문 사진 */}
      <div className="main-bg"></div>
      {/* 중앙 메인 정렬 영역 */}
      <div>{loadingState && <LoadingState />}</div>
      <main className="main-full">
        <Container>
          <Row xs={3}>
            {/* product 배열을 회전시켜서 반복한다. */}
            {product.map((shoes, index) => {
              return (
                <Col key={index} className="text-center">
                  <Product shoes={shoes} index={index} />
                </Col>
              );
            })}
          </Row>
        </Container>
      </main>
      <div className="d-flex justify-content-center align-items-center mb-3">
        <Button
          variant="primary"
          size="lg"
          onClick={async () => {
            let getUrl = "";
            if (loadingCount == 0) {
              getUrl = "https://zzzmini.github.io/js/react_data_01.json";
              setLoadingCount(loadingCount + 1);
            } else if (loadingCount == 1) {
              getUrl = "https://zzzmini.github.io/js/react_data_02.json";
              setLoadingCount(loadingCount + 1);
            } else {
              return;
            }
            console.log("==== 데이터 가져오기 시작 ====");
            setLoadingState(true);
            // axios로 데이터 가져오기
            try {
              const result = await axios(getUrl);
              console.log(result.data);
              console.log("==== product에 추가하기 ====");
              // let temp = [...product, ...result.data]
              // setProduct(temp)
              setProduct((prev) => [...prev, ...result.data]);
              console.log("==== 데이터 가져오기 종료 ====");
            } catch (error) {
              console.log("가져오기 실패", error);
            } finally {
              // 성공하든 실패하든 로딩 끝.
              setLoadingState(false);
            }
          }}
        >
          데이터 가져오기
        </Button>
      </div>
    </>
  );
}
export default Main;

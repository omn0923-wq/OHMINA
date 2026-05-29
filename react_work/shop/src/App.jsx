import "./App.css";
import data from "./data/shoes-data.js";
import { useState } from "react";
import Product from "./components/Product/index.jsx";
import nav from "./components/NavBar/index.jsx";
import Main from "./components/Main/index.jsx";
import NavBar from "./components/NavBar/index.jsx";
import { Routes, Route, Link } from "react-router-dom";
import Detail from "./components/Detail/index.jsx";
import About from "./components/About/index.jsx";
import Cart from "./components/Cart/index.jsx";

function App() {
  // 가져온 js 데이터 파일을 state에 넣는다.
  // router 처리는 App.jsx에 모아 놓는다.
  const [product, setProduct] = useState(data);
  return (
    <>
      <NavBar />
      {/* 라우터 처리 */}
      {/* Routes: 자바의 Controller Class */}
      <Routes>
        {/* Route: @GetMapping */}
        <Route
          path="/"
          element={<Main product={product} setProduct={setProduct} />}
        ></Route>
        <Route
          path="/detail/:id"
          element={<Detail product={product} />}
        ></Route>
        <Route path="/cart" element={<Cart />}></Route>
        <Route path="/about" element={<About />}>
          <Route path="member" element={<div>Member Subpage</div>}></Route>
          <Route path="location" element={<div>오시는 길</div>}></Route>
        </Route>
        {/* 404 처리를 함. */}
        <Route path="/*" element={<div>Page Not Found 404 Error</div>}></Route>
      </Routes>
    </>
  );
}

export default App;

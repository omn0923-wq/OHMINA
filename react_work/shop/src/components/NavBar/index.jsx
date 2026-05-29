import { Nav, Navbar, Container, NavDropdown } from "react-bootstrap";
import { useNavigate } from "react-router-dom";
// store import
import userStore from "../../store/user-store";

function NavBar() {
  // store에 저장되어 있는 userName을 가져오기.
  const { userName } = userStore();

  // 클릭할 때 또는 강제로 링크를 이동하도록 하는 Hook
  let navigate = useNavigate();
  return (
    <>
      <Navbar bg="dark" data-bs-theme="dark">
        <Container>
          <Navbar.Brand href="#home">Navbar</Navbar.Brand>
          <Nav className="me-auto">
            <Nav.Link
              onClick={() => {
                navigate("/");
              }}
            >
              Home
            </Nav.Link>
            {/* <Nav.Link
              onClick={() => {
                navigate("/detail");
              }}
            >
              Detail
            </Nav.Link> */}
            <Nav.Link
              onClick={() => {
                navigate("/cart");
              }}
            >
              Cart
            </Nav.Link>
            <Nav.Link
              onClick={() => {
                navigate("/about");
              }}
            >
              About
            </Nav.Link>
            <NavDropdown title="More" id="basic-nav-dropdown">
              <NavDropdown.Item
                onClick={() => {
                  navigate("/about/member");
                }}
              >
                Member
              </NavDropdown.Item>
              <NavDropdown.Item
                onClick={() => {
                  navigate("/about/location");
                }}
              >
                Location
              </NavDropdown.Item>
            </NavDropdown>
          </Nav>
          <Nav className="ms-auto align-items-center">
            <Nav.Link as="span">{`${userName} 님 로그인 됨`}</Nav.Link>
          </Nav>
        </Container>
      </Navbar>
    </>
  );
}

export default NavBar;

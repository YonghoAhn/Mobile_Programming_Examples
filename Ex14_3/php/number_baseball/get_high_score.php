<?php
//데이터베이스 연결 정보 설정
$host = "localhost";
$user = "root";
$pass = "12345";
$dbname = "number_baseball";
//MySQL 데이터베이스 연결 시도
$conn = new mysqli($host, $user, $pass, $dbname);
if ($conn->connect_error) {
    die("DB 연결 실패: " . $conn->connect_error);
}
//최소 시도 횟수를 가진 플레이어 조회 SQL 문
$sql = "SELECT player_name, attempts
        FROM scores
        WHERE attempts = (SELECT MIN(attempts) FROM scores)
        LIMIT 1";
//쿼리 실행 및 결과 가져오기
$result = $conn->query($sql);
$row = $result->fetch_assoc();
//결과를 JSON 형식으로 출력하여 안드로이드 앱으로 전송
echo json_encode($row);
//데이터베이스 연결 종료
$conn->close();
?>

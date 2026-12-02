<?php
$host = "localhost";
$user = "root";
$pass = "12345";
$dbname = "number_baseball";
$conn = new mysqli($host, $user, $pass, $dbname);
if ($conn->connect_error) {
    die("DB 연결 실패: " . $conn->connect_error);
}
//안드로이드 앱에서 전송된 POST 데이터 받기
$player = $_POST['player'] ?? '';
$attempts = $_POST['attempts'] ?? '';
//두 값이 모두 존재하는 경우만 DB에 저장
if($player && $attempts){
    $sql = "INSERT INTO scores (player_name, attempts) VALUES ('$player', '$attempts')";
    if ($conn->query($sql) === TRUE) {
        echo "점수 저장 성공!";
    } else {
     echo "오류: " . $conn->error;
    }
} else {
    echo "데이터 부족";
}
$conn->close();
?>

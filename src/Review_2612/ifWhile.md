반복문 (for문, while문, do-while문)
・반복문이 중첩 되어 있을경우 break문은 가장 가까운 반복문만 종료
・바깥쪽 반복문까지 종료시키리면 반복문에 이름(라벨)을 붙이고, "break이름;"을 사용

```java
for(...) {
  for(...) {
    break;
  }
}
```

 
```java
// 바깥쪽 for문도 종료시킬때는 라벨을붙여서 종료시킴.
Label:for(...) {
  for(...) {
    break Label;
  }
}
```
❌⭕ Quiz

⭕1. if문은 조건식의 결과에 따라 실행 흐름을 달리할 수 있다.
❌2. switch문에서 사용할 수 있는 변수의 타입은 int, double이 될 수 있다.
⭕3. for문은 카운터 변수로 지정한 횟수 만큼 반복시킬 때 사용할 수 있다.
⭕4. break문은 switch문,for문,while문을 종료할 때 사용할 수 있다.

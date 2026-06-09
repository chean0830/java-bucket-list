import java.util.List;

public class View {
    
    public View() {}

    public void showList(List<String> lists) {

        System.out.println();
        System.out.println("나의 버킷리스트");
        System.out.println("---------------");
        if (lists.size() < 1 ) {
            System.out.println("새 리스트를 추가해보세요");
        } else {
            for (int i = 0; i <lists.size(); i++) {
                System.out.println((i + 1) + ". " + lists.get(i));
            }
        }

        System.out.println("--------------------");
        System.out.println("|추가: add 리스트|삭제: drop 번호|완료: pass 번호|종료 end|");
    }
}

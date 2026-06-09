import java.util.ArrayList;
import java.util.List;

public class BucketList {
    
    private List<String> lists = new ArrayList<>();

    public BucketList() {
        addList("그리스 가기");
        addList("10억 벌기");
        addList("아파트 사기");
    }

    public List<String> getAll() {
        return lists;
    }

    public String getListByNumber(int number) {
        int index = number -1;
        if (index < 0 || index >= lists.size()) {
            throw new IllegalStateException("리스트를 찾을 수 없습니다");
        }
        return lists.get(index);
    }

    public void addList(String list) {
        if (list.trim().length() < 2) {
            throw new IllegalStateException("올바른 단어를 입력하세요");
        }
        lists.add(list);
    }

    public void removeList(int number) {
        int index = number -1;
        if (index < 0 || index >= lists.size()) {
            throw new IllegalStateException("리스트를 찾을 수 없습니다");
        }
        lists.remove(index);
    }

    public void passList(int number) {
        int index = number -1;
        if (index < 0 || index >= lists.size()) {
            throw new IllegalStateException("리스트를 찾을 수 없습니다");
        }
        if ((lists.get(index).startsWith("[완료]"))) {
            throw new IllegalStateException("이미 완료된 항목입니다");
        }
        lists.set(index, "[완료] " + lists.get(index));
    }
}

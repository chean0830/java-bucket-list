import java.util.List;

public class Controller {

    private BucketList bucketlist;
    private View view;

    public Controller(BucketList bucketlist, View view) {
        this.bucketlist = bucketlist;
        this.view = view;
    }

    public void listBucket() {
        List<String> lists = bucketlist.getAll();
        view.showList(lists);
    }

    public void addNewList(String list) {
        bucketlist.addList(list);
        List<String> lists = bucketlist.getAll();
        view.showList(lists);
    }

    public void dropList(int number) {
        bucketlist.removeList(number);
        List<String> lists = bucketlist.getAll();
        view.showList(lists);
    }

    public void passList(int number) {
        bucketlist.passList(number);
        List<String> lists = bucketlist.getAll();
        view.showList(lists);
    }
}

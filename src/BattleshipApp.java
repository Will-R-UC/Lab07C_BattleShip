public class BattleshipApp {
    static void main() {
        BattleshipModel model = new BattleshipModel();
        BattleshipView view = new BattleshipView();
        BattleshipController controller = new BattleshipController(model, view);

        view.setVisible(true);
    }
}

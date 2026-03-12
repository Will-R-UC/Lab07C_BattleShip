public class BattleshipController {
    private final BattleshipModel model;
    private final BattleshipView view;

    BattleshipController(BattleshipModel model, BattleshipView view) {
        this.model = model;
        this.view = view;
    }
}

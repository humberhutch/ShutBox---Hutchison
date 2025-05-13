import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GUIDriver2 extends Application {

	Die d1 = new Die(6);
	Die d2 = new Die(6);
	
	@Override
	public void start(Stage stage) throws Exception {
		VBox root = new VBox(10);
		root.setAlignment(Pos.CENTER);
		// Create the Button objects for each marker
		Button[] tileBtns = new Button[9];
		for (int i=0; i<tileBtns.length; i++) {
			 Button button = new Button (String.valueOf(i+1));
			 button.setStyle("-fx-background-color: #FFFFFF;");
			 tileBtns[i] = button;
		}
		
		// Create the markers
		Tile[] markers = new Tile[9];
		for (int i=0; i<markers.length; i++) {
			markers[i] = new Tile (i+1);
		}
		
		HBox btnBox = new HBox(10);
		for (Button b : tileBtns) {
			btnBox.getChildren().add(b);
			
			// add event handler
			b.setOnAction(e -> {
				int number = Integer.valueOf(b.getText());
				if (!markers[(number-1)].isDown()) {
					if (!markers[(number-1)].isSelected()) {
						// set the color for selection
						b.setStyle("-fx-background-color: #DAF7A6;");
						markers[(number-1)].select();
					}
					else {
						b.setStyle("-fx-background-color: #FFFFFF;");
						markers[(number-1)].deselect();
					}
				}
			});
		} // end of event handler for tile section buttons
		
		Button btnRoll = new Button("Roll 2 die");
		
		Label dieResult = new Label("");
		
		btnRoll.setOnAction(e-> {
			int sumDie = d1.roll() + d2.roll();
			dieResult.setText(String.valueOf(sumDie));
			btnRoll.setDisable(true);
		});
		
		Button lockIn = new Button ("Lock IN");
		lockIn.setOnAction(e-> {
			// determine the sum of the selected tiles
			int sum = 0;
			for (Tile t:markers) {
				if (t.isSelected()) {
					sum += t.getValue();
				}
			}
			System.out.println(sum);
			System.out.println(Integer.valueOf(dieResult.getText()));
			
			if (sum == Integer.valueOf(dieResult.getText())) {
				// disable the buttons that are selected and change color
				for (int i=0; i<markers.length; i++) {
					if (markers[i].isSelected()) {
						markers[i].deselect();
						markers[i].shut();
						tileBtns[i].setStyle("-fx-background-color:#ff99ff;");
						tileBtns[i].setDisable(true);
					}
				}
				// renable the roll
				dieResult.setText("");
				btnRoll.setDisable(false);
				
			}
			else {
				// clear the state of the buttons and provide feedback
				System.out.println("Bad match");
			}
			
		});
	
		btnBox.setAlignment(Pos.CENTER);
		root.getChildren().add(btnBox);
		root.getChildren().add(btnRoll);
		root.getChildren().add(dieResult);
		root.getChildren().add(lockIn);
		
		
		Scene scene = new Scene(root, 500, 500);
		stage.setScene(scene);	
		stage.show();

	}

	public static void main(String[] args) {
		launch();

	}

}

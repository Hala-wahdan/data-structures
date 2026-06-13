package application;
	
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;


public class Main extends Application {
	
	public static BorderPane root2;
	public static Stage stagee2;
	static Hash h = new Hash();
	public static MovieCatalog m = new MovieCatalog(h);
	
	//MovieCatalog catalog = new MovieCatalog(h);
	public static void showAlert(String title, String message, Alert.AlertType type) {
		Alert alert = new Alert(type);
		alert.setTitle(title);
		alert.setHeaderText(null);
		alert.setContentText(message);
		alert.showAndWait();
	}
	@Override
	public void start(Stage primaryStage) {
		
		try {

			Menu menu1 = new Menu("movies");
			Menu menu2 = new Menu("File");
			Menu menu5 = new Menu("Close");

			MenuBar mb = new MenuBar();
			mb.getMenus().addAll(menu1, menu2, menu5);

			// close
			MenuItem close = new MenuItem("Exit");

			menu5.getItems().add(close);

			close.setOnAction(new EventHandler<ActionEvent>() {
				@Override
				public void handle(ActionEvent arg0) {
					// TODO Auto-generated method stub
					System.exit(0);
				}

			});

			// movie
			MenuItem addm = new MenuItem("add Movie");
			MenuItem deletem = new MenuItem("delete Movie");
			MenuItem deleteall= new MenuItem("delete all Movies");

			MenuItem updatem = new MenuItem("update Movie");
			MenuItem searchm = new MenuItem("search Movie");
			MenuItem listm = new MenuItem("Print Sorted");
			MenuItem ppp = new MenuItem("Print Top and Least Ranked Movies");

			menu1.getItems().addAll(addm, deletem,deleteall, updatem, searchm, listm, ppp);

			addm.setOnAction(e -> {
				m.addMovie();
			});

			deletem.setOnAction(e -> {
				m.deleteMovie();
			});
			
			updatem.setOnAction(e -> {
				m.updateMovie();
			});
			
			searchm.setOnAction(e -> {
				m.searchMovie();
			});
			
			listm.setOnAction(e -> {
				m.printSortedMovies();
			});
			
			ppp.setOnAction(e -> {
				m.printTopAndLeastRankedMovies();
			});
			
			deleteall.setOnAction(e -> {
				h.deallocate();
                Main.showAlert("Success", "movies deleted successfully", Alert.AlertType.INFORMATION);

			});

			// file

			MenuItem Open = new MenuItem("read");
			MenuItem Save = new MenuItem("Save");

			menu2.getItems().addAll(Open, Save);
			
			Open.setOnAction(e -> {
				m.loadMoviesFromFile();
			});
			
			Save.setOnAction(e -> {
				m.saveMoviesToFile();
			});

			root2 = new BorderPane();
			root2.setTop(mb);

			ImageView img = new ImageView(new Image("movie.png"));
			img.setPreserveRatio(true);
			img.setFitWidth(1518);
			img.setFitHeight(888);

			root2.setCenter(img);

			stagee2 = primaryStage;

			// BorderPane root = new BorderPane();
			Scene scene = new Scene(root2, 400, 400);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.setMaximized(true);

			primaryStage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		launch(args);
	}
}

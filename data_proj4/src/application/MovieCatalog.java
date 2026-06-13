package application ;



import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;


public class MovieCatalog {
	
    private Hash hash;

    
    MovieCatalog(){
    	
    }
	MovieCatalog(Hash hash) {
		this.hash=hash;
	}

	public Hash getHash() {
		return hash;
	}

	public void setHash(Hash hash) {
		this.hash = hash;
	}

	public boolean exists(String title) {
	    return hash.find(title);
	}

	
	//add
	
	public void addMovie() {

	    Label titleLabel = new Label("add new movie");
	    titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2a2a2a;");

	    Label movieTitleLabel = new Label("movie title: ");
	    TextField movieTitletf = new TextField();
	    movieTitletf.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
	    movieTitletf.setMaxWidth(250);

	    Label yearLabel = new Label("release year: ");
	    DatePicker yearPicker = new DatePicker();
	    yearPicker.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
	    yearPicker.setMaxWidth(250);

	    Label ratingLabel = new Label("rating: ");
	    TextField ratingtf = new TextField();
	    ratingtf.setPromptText("eg: 9.5 ");
	    ratingtf.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
	    ratingtf.setMaxWidth(250);

	    Label descriptionLabel = new Label("description: ");
	    TextField descriptiontf = new TextField();
	    descriptiontf.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
	    descriptiontf.setMaxWidth(250);

	    Button addButton = new Button(" add movie ");
	    addButton.setStyle("-fx-background-color: #021e43; -fx-text-fill: white; -fx-background-radius: 10; -fx-padding: 5 15;");

	    VBox.setMargin(addButton, new Insets(10, 0, 0, 0));

	    addButton.setOnAction(e -> {
	    	
	        String title = movieTitletf.getText();
	        String ratingStr = ratingtf.getText();
	        String description = descriptiontf.getText();

	        if (title.isEmpty() || yearPicker.getValue() == null || ratingStr.isEmpty() || description.isEmpty()) {
	            Main.showAlert("", "please fill in all fields", Alert.AlertType.WARNING);
	            
	        } else if (!ratingStr.matches("\\d+(\\.\\d+)?")) {
	            Main.showAlert("", "rating must be a numeric value", Alert.AlertType.WARNING);
	            
	        } else if (exists(title)) {
	            Main.showAlert("", "the movie with is already exists", Alert.AlertType.WARNING);
	            
	            
	        } else {
	        	
	        	
	            int year = yearPicker.getValue().getYear();
	            double rating = Double.parseDouble(ratingStr);
	            Movie m = new Movie(title, description, year, rating);

	            if (!m.validateReleaseYear()) {
	                Main.showAlert("", "year must be between 1970 and 2025", Alert.AlertType.WARNING);
	            } else if (!m.validateRating()) {
	                Main.showAlert("", "rating must be between 0.0 and 10.0", Alert.AlertType.WARNING);
	            } else {
	                hash.add(m);
	                Main.showAlert("", "movie added successfully", Alert.AlertType.INFORMATION);
	            }
	        }
	    });

	    VBox vbox = new VBox(10);
	    vbox.setPadding(new Insets(20));
	    vbox.setStyle("-fx-background-color: #c7d4e5;");
	    
	    vbox.getChildren().addAll(titleLabel,  movieTitleLabel, movieTitletf, yearLabel, yearPicker, ratingLabel, ratingtf,
	    descriptionLabel, descriptiontf, addButton );

	    
	    
	    Main.root2.setCenter(vbox);
	}



	//delete
    
	
	public void deleteMovie() {

	    Label titleLabel = new Label("delete movie");
	    titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2a2a2a;");

	    Label movieTitleLabel = new Label("movie title:");
	    TextField movieTitletf = new TextField();
	    movieTitletf.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
	    movieTitletf.setMaxWidth(250);

	    Button deleteButton = new Button(" delete movie ");
	    deleteButton.setStyle("-fx-background-color: #021e43; -fx-text-fill: white; -fx-background-radius: 10; -fx-padding: 5 15;");
	    VBox.setMargin(deleteButton, new Insets(10, 0, 0, 0));

	    deleteButton.setOnAction(e -> {
	    	
	        String title = movieTitletf.getText();

	        if (title.isEmpty()) {
	            Main.showAlert("Input Error", "Please enter the movie title", Alert.AlertType.WARNING);
	            
	        } else if (!exists(title)) {
	            Main.showAlert("Not Found", "no movie found with this title", Alert.AlertType.WARNING);
	            
	        } else {
	        	
	            hash.delete(title);
	            Main.showAlert("Success", "movie deleted successfully", Alert.AlertType.INFORMATION);
	        }
	    });

	    VBox vbox = new VBox(10);
	    vbox.setPadding(new Insets(20));
	    vbox.setStyle("-fx-background-color: #c7d4e5;");
	    
	    vbox.getChildren().addAll( titleLabel,movieTitleLabel, movieTitletf,deleteButton
	    );

	    
	    Main.root2.setCenter(vbox);
	}

	//update 
	
	public void updateMovie() {

	    Label titleLabel = new Label("update movie");
	    titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2a2a2a;");

	    Label movieTitleLabel = new Label("movie title: ");
	    TextField movieTitletf = new TextField();
	    movieTitletf.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
	    movieTitletf.setMaxWidth(250);

	    Label yearLabel = new Label("new release year: ");
	    TextField yeartf = new TextField();
	    yeartf.setPromptText("eg: 2012");
	    yeartf.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
	    yeartf.setMaxWidth(250);

	    Label ratingLabel = new Label("new rating: ");
	    TextField ratingtf = new TextField();
	    ratingtf.setPromptText("eg: 8.7");
	    ratingtf.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
	    ratingtf.setMaxWidth(250);

	    Label descriptionLabel = new Label("new description:");
	    TextField descriptiontf = new TextField();
	    descriptiontf.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
	    descriptiontf.setMaxWidth(250);

	    Button updateButton = new Button(" update movie ");
	    updateButton.setStyle("-fx-background-color: #021e43; -fx-text-fill: white; -fx-background-radius: 10; -fx-padding: 5 15;");
	    VBox.setMargin(updateButton, new Insets(10, 0, 0, 0));

	    updateButton.setOnAction(e -> {
	    	
	        String title = movieTitletf.getText().trim();
	        String yearStr = yeartf.getText().trim();
	        String ratingStr = ratingtf.getText().trim();
	        String description = descriptiontf.getText().trim();

	        if (title.isEmpty() || yearStr.isEmpty() || ratingStr.isEmpty() || description.isEmpty()) {
	            Main.showAlert("Input Error", "Please fill in all fields", Alert.AlertType.WARNING);
	            
	        } else if (!yearStr.matches("\\d{4}")) {
	            Main.showAlert("Invalid Year", "year must be a 4-digit number", Alert.AlertType.WARNING);
	            
	        } else if (!ratingStr.matches("\\d+(\\.\\d+)?")) {
	            Main.showAlert("Invalid Rating", "rating must be a numeric value ", Alert.AlertType.WARNING);
	            
	        } else if (!exists(title)) {
	            Main.showAlert("Not Found", "no movie found with this title", Alert.AlertType.WARNING);
	            
	        } else {
	        	
	            int year = Integer.parseInt(yearStr);
	            double rating = Double.parseDouble(ratingStr);
	            Movie m = hash.get(title);

	            m.setDescription(description);
	            m.setReleaseYear(year);
	            m.setRating(rating);

	            if (!m.validateReleaseYear()) {
	                Main.showAlert("Invalid Year", "year must be between 1970 and 2025", Alert.AlertType.WARNING);
	                
	            } else if (!m.validateRating()) {
	                Main.showAlert("Invalid Rating", "rating must be between 0.0 and 10.0", Alert.AlertType.WARNING);
	                
	            } else {
	                Main.showAlert("Success", "movie updated successfully", Alert.AlertType.INFORMATION);
	            }
	        }
	    });

	    VBox vbox = new VBox(10);
	    vbox.setPadding(new Insets(20));
	    vbox.setStyle("-fx-background-color: #c7d4e5;");
	    vbox.getChildren().addAll(titleLabel,movieTitleLabel, movieTitletf, yearLabel, yeartf,  ratingLabel,
	    		ratingtf,descriptionLabel, descriptiontf,updateButton );

	    Main.root2.setCenter(vbox);
	}

	//search
	
	public void searchMovie() {

	    Label titleLabel = new Label("search movie");
	    titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2a2a2a;");

	    Label movieTitleLabel = new Label("movie title:");
	    TextField movieTitletf = new TextField();
	    movieTitletf.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
	    movieTitletf.setMaxWidth(250);

	   
	    TextArea ta = new TextArea();
	    ta.setEditable(false);
	    ta.setWrapText(true);
	    ta.setMaxWidth(400);
	    ta.setPrefRowCount(5);
	    ta.setStyle(
	        "-fx-background-radius: 10;" +
	        "-fx-border-radius: 10;" +
	        "-fx-padding: 10;" +
	        "-fx-font-size: 14px;" +
	        "-fx-control-inner-background: #ffffff;"
	    );

	    Button searchButton = new Button(" search movie ");
	    searchButton.setStyle("-fx-background-color: #021e43; -fx-text-fill: white; -fx-background-radius: 10; -fx-padding: 5 15;");
	    VBox.setMargin(searchButton, new Insets(10, 0, 0, 0));

	    searchButton.setOnAction(e -> {

	        String title = movieTitletf.getText();

	        if (title.isEmpty()) {
	            Main.showAlert("Input Error", "please enter the movie title", Alert.AlertType.WARNING);

	        } else if (!exists(title)) {
	            Main.showAlert("Not Found", "no movie found with this title", Alert.AlertType.WARNING);

	        } else {
	        	
	            Movie m = hash.get(title);
	            
	            StringBuilder info = new StringBuilder();
	            info.append("title: ").append(m.getTitle()).append("\n");
	            info.append("year: ").append(m.getReleaseYear()).append("\n");
	            info.append("rating: ").append(m.getRating()).append("\n");
	            info.append("description: ").append(m.getDescription()).append("\n");

	            ta.setText(info.toString());
	        }
	    });

	    VBox vbox = new VBox(10);
	    vbox.setPadding(new Insets(20));
	    vbox.setStyle("-fx-background-color: #c7d4e5;");
	    vbox.getChildren().addAll(titleLabel, movieTitleLabel, movieTitletf, searchButton, ta);

	    Main.root2.setCenter(vbox);
	}

	
	// print sorted
	
	int currentIndex = 0; // للتنقل بين خلايا الهاش

	public void printSortedMovies() {

	    Label titleLabel = new Label("print movies sorted");
	    titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2a2a2a;");

	    ComboBox<String> orderBox = new ComboBox<>();
	    orderBox.getItems().addAll("ascending", "descending");
	    orderBox.setMaxWidth(200);
	    orderBox.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");

	    Label infoLabel = new Label("index:  , height:  ");
	    infoLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #333;");

	    TableView<Movie> tableView = new TableView<>();

	    TableColumn<Movie, String> titleCol = new TableColumn<>("title");
	    titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
	    titleCol.setMinWidth(150);

	    TableColumn<Movie, Integer> yearCol = new TableColumn<>("Year");
	    yearCol.setCellValueFactory(new PropertyValueFactory<>("releaseYear"));
	    yearCol.setMinWidth(80);

	    TableColumn<Movie, Double> ratingCol = new TableColumn<>("Rating");
	    ratingCol.setCellValueFactory(new PropertyValueFactory<>("rating"));
	    ratingCol.setMinWidth(80);

	    TableColumn<Movie, String> descCol = new TableColumn<>("Description");
	    descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
	    descCol.setMinWidth(250);

	    tableView.getColumns().addAll(titleCol, yearCol, ratingCol, descCol);

	    Button prevBtn = new Button("Previous");
	    Button nextBtn = new Button("Next");

	    prevBtn.setStyle("-fx-background-color: #021e43; -fx-text-fill: white; -fx-background-radius: 10; -fx-padding: 5 15;");
	    nextBtn.setStyle("-fx-background-color: #021e43; -fx-text-fill: white; -fx-background-radius: 10; -fx-padding: 5 15;");

	    HBox navBox = new HBox(10, prevBtn, nextBtn);
	    navBox.setAlignment(Pos.CENTER);

	    Runnable loadTable = () -> {
	    	
	        if (orderBox.getValue() == null) return;

	        tableView.getItems().clear();
	        ArrayList<Movie> list = new ArrayList<>();

	        if (orderBox.getValue().contains("ascending")) {
	            hash.getTreeAt(currentIndex).Ascending(list);
	        } else {
	            hash.getTreeAt(currentIndex).Descending(list);
	        }

	        tableView.getItems().addAll(list);

	        int height = hash.getTreeAt(currentIndex).getHeight();
	        infoLabel.setText("index: " + currentIndex + " , height: " + height);

	        if (list.isEmpty()) {
	            Main.showAlert("Empty", "no movies in the hash table", Alert.AlertType.INFORMATION);
	        }
	    };

	    nextBtn.setOnAction(e -> {
	        currentIndex++;
	        if (currentIndex >= hash.getHashSize()) currentIndex = 0;
	        loadTable.run();
	    });

	    prevBtn.setOnAction(e -> {
	        currentIndex--;
	        if (currentIndex < 0) currentIndex = hash.getHashSize() - 1;
	        loadTable.run();
	    });

	    orderBox.setOnAction(e -> loadTable.run());
	    
	    
	    //  تحديد أول مكان فيه  افلام
	    for (int i = 0; i < hash.getHashSize(); i++) {
	        ArrayList<Movie> check = new ArrayList<>();
	        hash.getTreeAt(i).Ascending(check);
	        if (!check.isEmpty()) {
	            currentIndex = i;
	            break;
	        }
	    }

	  
	    if (hash.getHashSize() > 0) {
	        orderBox.setValue("ascending");
	        loadTable.run();
	    }

	    VBox vbox = new VBox(10);
	    vbox.setPadding(new Insets(20));
	    vbox.setStyle("-fx-background-color: #c7d4e5;");
	    vbox.getChildren().addAll(titleLabel, orderBox, infoLabel, tableView, navBox);

	    Main.root2.setCenter(vbox);

	   
	}


	
	//print top and least 
	
	public void printTopAndLeastRankedMovies() {
		
	    Label titleLabel = new Label("top and least Rated movies");
	    titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2a2a2a;");

	    VBox container = new VBox(15);
	    container.setPadding(new Insets(20));
	    container.setStyle("-fx-background-color: #c7d4e5;");
	    container.getChildren().add(titleLabel);

	    for (int i = 0; i < hash.getHashSize(); i++) {
	        AVL tree = hash.getTreeAt(i);
	        Movie top = tree.getMaxRatedMovie();
	        Movie least = tree.getMinRatedMovie();

	        if (top == null && least == null) continue;

	        VBox cellBox = new VBox(5);
	        cellBox.setStyle("-fx-border-color: #555; -fx-border-radius: 8; -fx-padding: 10; -fx-background-color: #e6edf4;");
	        Label indexLabel = new Label("Hash Cell Index: " + i + " | AVL Height: " + tree.getHeight());
	        indexLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #1e1e1e;");

	        if (top != null) {
	            Label topLabel = new Label(" top Rated: " + top.getTitle() + "  ( " + top.getRating() + ")");
	            topLabel.setStyle("-fx-text-fill: #0c2241; -fx-font-size: 16px;");
	            cellBox.getChildren().add(topLabel);
	        }

	        if (least != null) {
	            Label leastLabel = new Label("least Rated: " + least.getTitle() + "  ( " + least.getRating() + ")");
	            leastLabel.setStyle("-fx-text-fill: #0c2241; -fx-font-size: 16px;");
	            
	            
	            // تأكد ما تطبع نفس الفيلم مرتين (إذا الأعلى = الأقل)
	            if (top == null || !top.getTitle().equals(least.getTitle()))
	                cellBox.getChildren().add(leastLabel);
	        }

	        container.getChildren().addAll(indexLabel, cellBox);
	    }

	    Main.root2.setCenter(container);
	}

// read from file 
	
	public void loadMoviesFromFile() {
	    try {
	        File file = new File("movies");
	        if (!file.exists()) {
	            Main.showAlert("Error", "File not found: movies.txt", Alert.AlertType.ERROR);
	            return;
	        }

	        BufferedReader br = new BufferedReader(new FileReader(file));
	        String line;
	        int lineNum = 0;

	        while ((line = br.readLine()) != null) {
	            lineNum++;
	            String titleLine = line.trim();
	            if (titleLine.isEmpty()) continue;

	            String descLine = br.readLine(); lineNum++;
	            String yearLine = br.readLine(); lineNum++;
	            String ratingLine = br.readLine(); lineNum++;
	            br.readLine(); // skip blank

	            if (descLine == null || yearLine == null || ratingLine == null) {
	                Main.showAlert("Error", "Unexpected end of file at line " + lineNum, Alert.AlertType.ERROR);
	                br.close();
	                return;
	            }

	            descLine = descLine.trim();
	            yearLine = yearLine.trim();
	            ratingLine = ratingLine.trim();

	            if (!titleLine.startsWith("Title: ") ||
	                !descLine.startsWith("Description: ") ||
	                !yearLine.startsWith("Release Year: ") ||
	                !ratingLine.startsWith("Rating: ")) {
	                Main.showAlert("Error", "Invalid format at lines " + (lineNum - 4) + " to " + lineNum, Alert.AlertType.ERROR);
	                br.close();
	                return;
	            }

	            String title = titleLine.replace("title:", "").trim();
	            String desc = descLine.replace("description:", "").trim();
	            int year;
	            double rating;

	            try {
	                year = Integer.parseInt(yearLine.replace("Release Year:", "").trim());
	                rating = Double.parseDouble(ratingLine.replace("Rating:", "").trim());
	            } catch (NumberFormatException e) {
	                Main.showAlert("Error", "invalid number format at lines " + (lineNum - 2) + " or " + (lineNum - 1), Alert.AlertType.ERROR);
	                br.close();
	                return;
	            }

	            Movie m = new Movie(title, desc, year, rating);
	            if (!m.validateReleaseYear()) {
	                Main.showAlert("Error", "release year out of range at line " + (lineNum - 2), Alert.AlertType.ERROR);
	                br.close();
	                return;
	            }
	            if (!m.validateRating()) {
	                Main.showAlert("Error", "rating out of range at line " + (lineNum - 1), Alert.AlertType.ERROR);
	                br.close();
	                return;
	            }

	            hash.add(m);
	        }

	        br.close();
	        Main.showAlert("Success", "movies loaded successfully into memory.", Alert.AlertType.INFORMATION);

	    } catch (IOException e) {
	        e.printStackTrace();
	        Main.showAlert("Error", "failed to load file.\n" + e.getMessage(), Alert.AlertType.ERROR);
	    }
	}

	// save to file 

	
	public void saveMoviesToFile() {
	    try {
	        FileWriter writer = new FileWriter("movies"); 

	        ArrayList<Movie> allMovies = hash.getAllMovies(); 

	        if (allMovies.isEmpty()) {
	            Main.showAlert("Info", "There are no movies to save.", Alert.AlertType.INFORMATION);
	            writer.close();
	            return;
	        }

	        for (int i = 0; i < allMovies.size(); i++) {
	            Movie m = allMovies.get(i);
	            writer.write("Title: " + m.getTitle() + "\n");
	            writer.write("Description: " + m.getDescription() + "\n");
	            writer.write("Release Year: " + m.getReleaseYear() + "\n");
	            writer.write("Rating: " + m.getRating() + "\n\n");
	        }


	        writer.close();
	        Main.showAlert("Success", "Movies saved successfully to movies file", Alert.AlertType.INFORMATION);

	    } catch (IOException e) {
	        Main.showAlert("Error", "Failed to save to file.\n" + e.getMessage(), Alert.AlertType.ERROR);
	    }
	}

	
}

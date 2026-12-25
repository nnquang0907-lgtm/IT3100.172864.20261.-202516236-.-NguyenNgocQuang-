package hust.soict.cs.aims.screen.customer.controller;

import hust.soict.cs.aims.cart.Cart;
import hust.soict.cs.aims.exception.LimitExceededException;
import hust.soict.cs.aims.exception.PlayerException;
import hust.soict.cs.aims.media.Disc;
import hust.soict.cs.aims.media.Media;
import hust.soict.cs.aims.media.Playable;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class ItemController {

    private Cart cart;
    private Media media;

    @FXML
    private Button btnAddToCart;

    @FXML
    private Button btnPlay;

    @FXML
    private Label lblCost;

    @FXML
    private Label lblTitle;

    public ItemController(Cart cart) {
        this.cart = cart;
    }

    public void setData(Media media) {
        this.media = media;
        lblTitle.setText(media.getTitle());
        lblCost.setText(media.getCost() + " $");
        if (media instanceof Playable) {
            btnPlay.setVisible(true);
        } else {
            btnPlay.setVisible(false);
            HBox.setMargin(btnAddToCart, new Insets(0, 0, 0, 60));
        }
    }

    @FXML
    void btnAddToCartClicked(ActionEvent event) {
        if (cart == null || media == null) {
            return;
        }
        Alert alert;
        try {
            boolean added = cart.addMedia(media);
            if (added) {
                alert = new Alert(AlertType.INFORMATION);
                alert.setContentText(media.getTitle() + " has been added to the cart.");
            } else {
                alert = new Alert(AlertType.WARNING);
                alert.setContentText(media.getTitle() + " is already in the cart.");
            }
        } catch (LimitExceededException e) {
            System.err.println(e.getMessage());
            alert = new Alert(AlertType.ERROR);
            alert.setContentText(e.getMessage());
        }
        alert.setTitle("Add to Cart");
        alert.setHeaderText(null);
        alert.showAndWait();
    }

    @FXML
    void btnPlayClicked(ActionEvent event) {
        if (media instanceof Playable) {
            showPlayDialog(media);
        }
    }

    public static void showPlayDialog(Media media) {
        if (!(media instanceof Playable playable)) {
            return;
        }
        Alert alert;
        try {
            playable.play();
            if (media instanceof Disc disc) {
                alert = new Alert(AlertType.INFORMATION);
                alert.setContentText("Playing: " + disc.getTitle() + "\nLength: " + disc.getLength());
            } else {
                alert = new Alert(AlertType.INFORMATION);
                alert.setContentText("Playing: " + media.getTitle());
            }
        } catch (PlayerException e) {
            System.err.println(e.getMessage());
            System.err.println(e.toString());
            e.printStackTrace();
            alert = new Alert(AlertType.ERROR);
            alert.setContentText(e.getMessage());
        }
        alert.setTitle("Play Media");
        alert.setHeaderText(null);
        alert.showAndWait();
    }

}

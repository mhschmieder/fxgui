/*
 * MIT License
 *
 * Copyright (c) 2020, 2027 Mark Schmieder. All rights reserved.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 *
 * This file is part of the fxgui Library
 *
 * You should have received a copy of the MIT License along with the fxgui
 * Library. If not, see <https://opensource.org/licenses/MIT>.
 *
 * Project: https://github.com/mhschmieder/fxgui
 */
package com.mhschmieder.fxgui.layout;

import com.mhschmieder.fxcontrols.action.DefaultActions;
import com.mhschmieder.fxcontrols.control.LabeledControlFactory;
import com.mhschmieder.jcommons.util.ClientProperties;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.HeaderBar;

/**
 * This is a bare-bones default header bar for buttons that are common to many
 * header bars, and it can be used as a base class for extended header bars. It
 * currently contains only a Reset Button, but it may eventually add additional
 * buttons that are common enough to want to avoid copy/paste code.
 */
public class DefaultHeaderBar extends HeaderBar {

    // Declare Header Bar buttons for shortcuts, etc.
    public Button resetButton;

    // Default constructor
    public DefaultHeaderBar( final ClientProperties pClientProperties,
                             final DefaultActions defaultActions ) {
        // Always call the superclass constructor first!
        super();

        try {
            initHeaderBar( pClientProperties, defaultActions );
        }
        catch ( final Exception ex ) {
            ex.printStackTrace();
        }
    }

    private void initHeaderBar(
            final ClientProperties pClientProperties,
            final DefaultActions defaultActions ) {
        // Make the nodes for the Header Bar.
        // NOTE: If more nodes are needed, put them in a BorderPane or HBox.
        resetButton = LabeledControlFactory.getResetButton(
                pClientProperties,
                defaultActions.resetAction );
        final double buttonWidth = 96.0d;
        resetButton.setMinWidth( buttonWidth );
        resetButton.setMaxWidth( buttonWidth );
        resetButton.setPrefWidth( buttonWidth );

        // NOTE: Don't provide vertical margins as this will be used in a frame
        //  title bar that probably already has its own margins in place.
        setMargin( resetButton, new Insets(
                0.0d, 6.0d, 0.0d, 6.0d ) );
        setCenter( resetButton );
    }
}

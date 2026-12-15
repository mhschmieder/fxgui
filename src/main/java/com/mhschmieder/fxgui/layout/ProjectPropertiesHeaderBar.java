/*
 * MIT License
 *
 * Copyright (c) 2020, 2026 Mark Schmieder. All rights reserved.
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
 * This file is part of the fxcontrols Library
 *
 * You should have received a copy of the MIT License along with the fxcontrols
 * Library. If not, see <https://opensource.org/licenses/MIT>.
 *
 * Project: https://github.com/mhschmieder/fxcontrols
 */
package com.mhschmieder.fxgui.layout;

import com.mhschmieder.fxcontrols.action.ProjectPropertiesActions;
import com.mhschmieder.fxcontrols.control.LabeledControlFactory;
import com.mhschmieder.jcommons.util.ClientProperties;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.HeaderBar;

public final class ProjectPropertiesHeaderBar extends HeaderBar {

    // Declare Header Bar buttons for shortcuts, etc.
    public Button resetButton;

    // Default constructor
    public ProjectPropertiesHeaderBar( final ClientProperties pClientProperties,
                                       final ProjectPropertiesActions projectPropertiesActions ) {
        // Always call the superclass constructor first!
        super();

        try {
            initHeaderBar( pClientProperties, projectPropertiesActions );
        }
        catch ( final Exception ex ) {
            ex.printStackTrace();
        }
    }

    private void initHeaderBar(
            final ClientProperties pClientProperties,
            final ProjectPropertiesActions projectPropertiesActions ) {
        // Make the nodes for the Header Bar.
        // NOTE: If more nodes are needed, put them in a BorderPane or HBox.
        resetButton = LabeledControlFactory.getResetButton(
                pClientProperties,
                projectPropertiesActions.resetAction );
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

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
package com.mhschmieder.fxgui.stage;

import com.mhschmieder.fxcontrols.action.DefaultActions;
import com.mhschmieder.fxgui.layout.DefaultHeaderBar;
import com.mhschmieder.fxcontrols.model.ProjectProperties;
import com.mhschmieder.fxgui.layout.ProjectPropertiesPane;
import com.mhschmieder.jcommons.branding.ProductBranding;
import com.mhschmieder.jcommons.util.ClientProperties;

import java.util.Locale;

import javafx.scene.Node;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.HeaderBar;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.StageStyle;

public final class ProjectPropertiesEditor extends XStage {

    // Default window locations and dimensions.
    private static final double PROJECT_PROPERTIES_EDITOR_WIDTH_DEFAULT
            = 590.0d;
    private static final double PROJECT_PROPERTIES_EDITOR_HEIGHT_DEFAULT
            = 400.0d;

    // Declare the actions.
    public DefaultActions actions;

    // Declare the main Header Bar.
    public DefaultHeaderBar headerBar;

    // Declare the main content pane.
    public ProjectPropertiesPane projectPropertiesPane;

    // Cache the Project Category for reference during label creation.
    private String projectCategory;

    public ProjectPropertiesEditor( final String pProjectCategory,
                                    final ProductBranding pProductBranding,
                                    final ClientProperties pClientProperties ) {
        // Always call the superclass constructor first!
        // NOTE: The window key prefix is bumped whenever default size changes.
        super( StageStyle.EXTENDED,
               Modality.NONE,
               pProjectCategory + " Properties",
               pProjectCategory.toLowerCase( Locale.US )
               + "Properties3",
               true,
               true,
               false,
               pProductBranding,
               pClientProperties );

        projectCategory = pProjectCategory;

        try {
            initStage( true );
        }
        catch ( final Exception ex ) {
            ex.printStackTrace();
        }
    }

    private void initStage( final boolean resizable ) {
        // Have the superclass initialize its content.
        initStage( "/icons/everaldo/PackageEditors16.png",
                   PROJECT_PROPERTIES_EDITOR_WIDTH_DEFAULT,
                   PROJECT_PROPERTIES_EDITOR_HEIGHT_DEFAULT,
                   resizable );
    }

    // Add the Header Bar for this Extended Stage.
    @Override
    public HeaderBar loadHeaderBar() {
        // Build the Header Bar for this Extended Stage.
        headerBar = new DefaultHeaderBar( clientProperties, actions );

        // Return the Header Bar so the superclass can use it.
        return headerBar;
    }

    // Load the relevant actions for this Stage.
    @Override
    protected void loadActions() {
        // The tool tip for "Reset" is unique per context so it isn't in the
        // locale-sensitive resources for the generic action lookup.
        final String tooltipText = "Reset " + projectCategory
                                   + " Properties to Blank Fields";

        // Make all the actions.
        actions = new DefaultActions( tooltipText, clientProperties );
    }

    // Add all the relevant action handlers.
    @Override
    protected void addActionHandlers() {
        // Load the action handler for the "Reset" action.
        actions.resetAction.setEventHandler( evt -> doReset() );
    }

    // Add the Header Bar's event listeners.
    // TODO: Use appropriate methodology to add an action linked to both the
    //  Header Bar buttons and their associated menu items, so that when one is
    //  disabled the other is as well. Is this already true of what we do?
    @Override
    protected void addHeaderBarListeners() {
        // Detect the ENTER key while the Reset Button has focus, and use it to
        // trigger its action (standard expected behavior).
        headerBar.resetButton.setOnKeyReleased( keyEvent -> {
            final KeyCombination keyCombo
                    = new KeyCodeCombination( KeyCode.ENTER );
            if ( keyCombo.match( keyEvent ) ) {
                // Trigger the Reset action.
                doReset();

                // Consume the ENTER key so it doesn't get processed twice.
                keyEvent.consume();
            }
        } );
    }

    @Override
    protected Node loadContent() {
        // Instantiate and return the custom Content Node.
        projectPropertiesPane = new ProjectPropertiesPane( projectCategory,
                                                           clientProperties );
        return projectPropertiesPane;
    }

    // Reset all fields to the default values, regardless of state.
    @Override
    protected void reset() {
        // Forward this method to the Project Properties Pane.
        projectPropertiesPane.reset();
    }

    @Override
    public void setForegroundFromBackground( final Color backColor ) {
        // Take care of general styling first, as that also loads shared
        // variables.
        super.setForegroundFromBackground( backColor );

        // Forward this method to the Project Properties Pane.
        projectPropertiesPane.setForegroundFromBackground( backColor );
    }

    @Override
    public void updateView() {
        // Forward this reference to the Project Properties Pane.
        projectPropertiesPane.updateView();
    }

    private void doReset() {
        reset();
    }

    /**
     * Sets a custom text string for the Project Type Label.
     * <p>
     * For example, in some application domains, the terminology is "Scenario".
     *
     * @param pProjectTypeLabel the custom text to use for Project Type
     */
    public void setProjectTypeLabel( final String pProjectTypeLabel ) {
        // Forward this method to the Project Properties Pane.
        projectPropertiesPane.setProjectTypeLabel( pProjectTypeLabel );
    }

    /**
     * Sets a custom text string for the Project Location Label.
     * <p>
     * For example, in some application domains, the terminology is "Venue".
     *
     * @param pProjectLocationLabel the custom text to use for Project Location
     */
    public void setProjectLocationLabel( final String pProjectLocationLabel ) {
        // Forward this method to the Project Properties Pane.
        projectPropertiesPane.setProjectLocationLabel( pProjectLocationLabel );
    }

    /**
     * Sets a custom text string for the Project Author Label.
     * <p>
     * For example, in some application domains, the terminology is "Designer".
     *
     * @param pProjectAuthorLabel the custom text to use for Project Author
     */
    public void setProjectAuthorLabel( final String pProjectAuthorLabel ) {
        // Forward this method to the Project Properties Pane.
        projectPropertiesPane.setProjectAuthorLabel( pProjectAuthorLabel );
    }

    public ProjectProperties getProjectProperties() {
        // Forward this method to the Project Properties Pane.
        return projectPropertiesPane.getProjectProperties();
    }

    // Set and propagate the Project Properties reference.
    // NOTE: This should be done only once, to avoid breaking bindings.
    public void setProjectProperties(
            final ProjectProperties pProjectProperties ) {
        // Forward this reference to the Project Properties Pane.
        projectPropertiesPane.setProjectProperties( pProjectProperties );
    }
}

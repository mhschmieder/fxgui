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
import com.mhschmieder.fxcontrols.model.MeasurementUnitProperties;
import com.mhschmieder.fxgui.layout.MeasurementUnitsPane;
import com.mhschmieder.jcommons.branding.ProductBranding;
import com.mhschmieder.jcommons.util.ClientProperties;

import javafx.scene.Node;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.HeaderBar;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.StageStyle;

public final class MeasurementUnitsStage extends XStage {

    public static final String MEASUREMENT_UNITS_FRAME_TITLE_DEFAULT
            = "Measurement Units";

    // Default window locations and dimensions.
    private static final double MEASUREMENT_UNITS_FRAME_WIDTH_DEFAULT = 320.0d;
    private static final double MEASUREMENT_UNITS_FRAME_HEIGHT_DEFAULT = 260.0d;

    // Declare the actions.
    public DefaultActions actions;

    // Declare the Header Bar.
    public DefaultHeaderBar headerBar;

    // Declare the main content pane.
    public MeasurementUnitsPane measurementUnitsPane;

    public MeasurementUnitsStage( final boolean needDistanceUnits,
                                  final boolean needAngleUnits,
                                  final boolean needMassUnits,
                                  final boolean needTemperatureUnits,
                                  final boolean needPressureUnits,
                                  final ProductBranding pProductBranding,
                                  final ClientProperties pClientProperties ) {
        // Always call the superclass constructor first!
        // NOTE: The window key prefix is bumped whenever default size changes.
        super( StageStyle.EXTENDED,
               Modality.NONE,
               MEASUREMENT_UNITS_FRAME_TITLE_DEFAULT,
               "measurementUnits1",
               false,
               false,
               false,
               pProductBranding,
               pClientProperties );

        try {
            initStage( needDistanceUnits,
                       needAngleUnits,
                       needMassUnits,
                       needTemperatureUnits,
                       needPressureUnits );
        }
        catch ( final Exception ex ) {
            ex.printStackTrace();
        }
    }

    private void initStage( final boolean needDistanceUnits,
                            final boolean needAngleUnits,
                            final boolean needMassUnits,
                            final boolean needTemperatureUnits,
                            final boolean needPressureUnits ) {
        // Have the superclass initialize its content.
        initStage( "/icons/led24/RulerCorner16.png",
                   MEASUREMENT_UNITS_FRAME_WIDTH_DEFAULT,
                   MEASUREMENT_UNITS_FRAME_HEIGHT_DEFAULT,
                   false );

        // TODO: Cache and handle the flags for which optional units to include.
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
        // Make all the actions.
        actions = new DefaultActions(
                "Reset to Default Scientific Units",
                clientProperties );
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

                // Consume the ENTER key so that it doesn't get processed twice.
                keyEvent.consume();
            }
        } );
    }

    @Override
    protected Node loadContent() {
        // Instantiate and return the custom Content Node.
        measurementUnitsPane = new MeasurementUnitsPane( clientProperties );
        return measurementUnitsPane;
    }

    // Reset all fields to the default values, regardless of state.
    // NOTE: This is done from the view vs. the model, as there may be more than
    //  one component per property.
    @Override
    protected void reset() {
        // Forward this method to the Measurement Units Pane.
        measurementUnitsPane.reset();
    }

    @Override
    public void setForegroundFromBackground( final Color backColor ) {
        // Take care of general styling first, as that also loads shared
        // variables.
        // NOTE: In the extended stage context, this includes the title bar.
        super.setForegroundFromBackground( backColor );

        // Forward this method to the Measurement Units Pane.
        measurementUnitsPane.setForegroundFromBackground( backColor );
    }

    private void doReset() {
        reset();
    }

    // Set and propagate the Measurement Units reference.
    // NOTE: This should be done only once, to avoid breaking bindings.
    public void setMeasurementUnits(
            final MeasurementUnitProperties pMeasurementUnitProperties ) {
        // Forward this reference to the Measurement Units Pane.
        measurementUnitsPane.setMeasurementUnits( pMeasurementUnitProperties );
    }
}

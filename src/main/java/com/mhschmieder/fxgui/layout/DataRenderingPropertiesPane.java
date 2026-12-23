/*
 * MIT License
 *
 * Copyright (c) 2024, 2027 Mark Schmieder. All rights reserved.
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

import com.mhschmieder.fxcontrols.model.DataRenderingProperties;
import com.mhschmieder.fxcontrols.control.ControlUtilities;
import com.mhschmieder.fxcontrols.control.DoubleEditor;
import com.mhschmieder.fxcontrols.control.IntegerEditor;
import com.mhschmieder.fxcontrols.control.ListViewUtilities;
import com.mhschmieder.fxcontrols.control.XComboBox;
import com.mhschmieder.fxcontrols.util.RegionUtilities;
import com.mhschmieder.fxgraphics.paint.ForegroundManager;
import com.mhschmieder.fxgui.util.GuiUtilities;
import com.mhschmieder.jcommons.util.ClientProperties;
import com.mhschmieder.jgraphics.image.DataSmoothing;
import com.mhschmieder.jmath.geometry.euclidean.LightSourceDirection;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

public class DataRenderingPropertiesPane extends BorderPane implements
                                                            ForegroundManager {

    public XComboBox< LightSourceDirection > lightSourceDirectionSelector;
    public IntegerEditor shadingHeightEditor;
    public XComboBox< DataSmoothing > dataSmoothingSelector;

    // Declare a local cache of the Data Rendering Properties model.
    protected DataRenderingProperties dataRenderingProperties;

    // New sample step rendering factor that takes the place of the indirect use
    // of the Data Smoothing choice that had complex hard-to-control results.
    protected DoubleEditor sampleStepEditor;

    // Flag for whether this instance supports shading parameters.
    protected boolean supportsShading;

    public DataRenderingPropertiesPane( final ClientProperties pClientProperties,
                                        final boolean pSupportsShading ) {
        supportsShading = pSupportsShading;

        // Always call the superclass constructor first!
        super();

        try {
            initPane( pClientProperties );
        }
        catch ( final Exception ex ) {
            ex.printStackTrace();
        }
    }

    private void initPane( final ClientProperties pClientProperties ) {
        final double labelWidth = 170.0d;
        final double controlWidth = 230.0d;

        // NOTE: We give editors a bit of extra height due to font size
        //  differences on macOS and Linux, so the comma doesn't clip. This is
        //  best done via font.css, font-mac.css, etc. using "em" units.
        final double editorHeight = 26.0d;

        final Label lightSourceDirectionLabel
                = ControlUtilities.getControlLabel( "Shading Light Source" );
        lightSourceDirectionLabel.setAlignment( Pos.CENTER_LEFT );
        lightSourceDirectionLabel.setPrefWidth( labelWidth );

        final Label shadingHeightLabel = ControlUtilities.getControlLabel(
                "Shading Height Multiplier" );
        shadingHeightLabel.setAlignment( Pos.CENTER_LEFT );
        shadingHeightLabel.setPrefWidth( labelWidth );

        final Label dataSmoothingLabel = ControlUtilities.getControlLabel(
                "Data Smoothing" );
        dataSmoothingLabel.setAlignment( Pos.CENTER_LEFT );
        dataSmoothingLabel.setPrefWidth( labelWidth );

        final Label sampleStepLabel = ControlUtilities.getControlLabel(
                "Sample Step to Display" );
        sampleStepLabel.setAlignment( Pos.CENTER_LEFT );
        sampleStepLabel.setPrefWidth( labelWidth );

        lightSourceDirectionSelector = ListViewUtilities.makeLabeledSelector(
                pClientProperties,
                LightSourceDirection.values(),
                "Location of Light Source for Shading Non-Volume Data",
                LightSourceDirection.defaultValue() );
        lightSourceDirectionSelector.setPrefHeight( editorHeight );
        lightSourceDirectionSelector.setPrefWidth( controlWidth );

        shadingHeightEditor = new IntegerEditor(
                pClientProperties,
                "0",
                "Allows Shading to be Emphasized by Increasing"
                + " Apparent Height",
                true,
                0,
                Integer.MAX_VALUE );
        shadingHeightEditor.setPrefHeight( editorHeight );
        shadingHeightEditor.setPrefWidth( controlWidth );
        shadingHeightEditor.setMeasurementUnitString( "" );

        dataSmoothingSelector = ListViewUtilities.makeLabeledSelector(
                pClientProperties,
                DataSmoothing.values(),
                "Conditionally Smooths Low Resolution Data before"
                + " Displaying It",
                DataSmoothing.defaultValue() );
        dataSmoothingSelector.setPrefHeight( editorHeight );
        dataSmoothingSelector.setPrefWidth( controlWidth );

        sampleStepEditor = new DoubleEditor(
                pClientProperties,
                "0.6",
                "Sets the Rendering Scale Factor Resolution for"
                + " Overlay Images",
                true,
                1,
                1,
                1,
                1,
                0.1d,
                1.0d,
                0.6d,
                0.1d );

        final GridPane gridPane = new GridPane();
        gridPane.setHgap( 4.0d );
        gridPane.setVgap( 8.0d );

        final Label renderingHeader = GuiUtilities.getInfoLabel( "Rendering" );
        renderingHeader.setAlignment( Pos.CENTER );
        GridPane.setHalignment( renderingHeader, HPos.CENTER );

        int rowIndex = 0;
        gridPane.add( renderingHeader, 0, rowIndex, 2, 1 );
        rowIndex++;
        if ( supportsShading ) {
            gridPane.add( lightSourceDirectionLabel, 0, rowIndex );
            gridPane.add( lightSourceDirectionSelector, 1, rowIndex );
            rowIndex++;
            gridPane.add( shadingHeightLabel, 0, rowIndex );
            gridPane.add( shadingHeightEditor, 1, rowIndex );
            rowIndex++;
            gridPane.add( dataSmoothingLabel, 0, rowIndex );
            gridPane.add( dataSmoothingSelector, 1, rowIndex );
            rowIndex++;
        }
        gridPane.add( dataSmoothingLabel, 0, rowIndex );
        gridPane.add( dataSmoothingSelector, 1, rowIndex );
        rowIndex++;
        gridPane.add( sampleStepLabel, 0, rowIndex );
        gridPane.add( sampleStepEditor, 1, rowIndex );

        gridPane.setAlignment( Pos.CENTER );
        gridPane.setPadding( new Insets( 12.0d ) );

        setCenter( gridPane );

        // This is a volatile reference that is used only for bindings and dirty
        // flag handling as the associated layout parent gets updated for each
        // animat selection, so there is no reason to pass in this reference.
        dataRenderingProperties = new DataRenderingProperties(
                LightSourceDirection.defaultValue(),
                20,
                DataSmoothing.IMAGE_BICUBIC );

        // Now it is safe to bind the model properties to the GUI.
        bindProperties();
    }

    protected void bindProperties() {
        if ( supportsShading ) {
            lightSourceDirectionSelector.valueProperty()
                                        .bindBidirectional(
                                                dataRenderingProperties
                                                        .lightSourceDirectionProperty() );
            shadingHeightEditor.valueProperty()
                               .bindBidirectional( dataRenderingProperties
                                                           .shadingHeightMultiplierProperty() );
        }
        dataSmoothingSelector.valueProperty()
                             .bindBidirectional( dataRenderingProperties
                                                         .dataSmoothingProperty() );

        sampleStepEditor.valueProperty()
                        .bindBidirectional( dataRenderingProperties
                                                    .sampleStepProperty() );
    }

    protected void unbindProperties() {
        if ( supportsShading ) {
            lightSourceDirectionSelector.valueProperty().unbind();
            shadingHeightEditor.valueProperty().unbind();
        }
        dataSmoothingSelector.valueProperty().unbind();
        sampleStepEditor.valueProperty().unbind();
    }

    public final void saveEdits() {
        // NOTE: Currently there is nothing to do as all the data is saved in
        //  the controls themselves.
    }

    @Override
    public void setForegroundFromBackground( final Color backColor ) {
        // Set the new Background first, so it sets context for CSS derivations.
        final Background background = RegionUtilities.makeRegionBackground(
                backColor );
        setBackground( background );
    }

    public void updateDataRenderingProperties(
            final LightSourceDirection pLightSourceDirection,
            final int pShadingHeightMultiplier,
            final DataSmoothing pDataSmoothing ) {
        dataRenderingProperties.setLightSourceDirection( pLightSourceDirection );
        dataRenderingProperties.setShadingHeightMultiplier(
                pShadingHeightMultiplier );
        dataRenderingProperties.setDataSmoothing( pDataSmoothing );
    }

    public DataRenderingProperties getDataRenderingProperties() {
        return dataRenderingProperties;
    }

    public void setDataRenderingProperties(
            final DataRenderingProperties pDataRenderingProperties ) {
        unbindProperties();
        dataRenderingProperties = pDataRenderingProperties;
        bindProperties();
    }

    public void reset() {
        dataRenderingProperties.setLightSourceDirection(
                LightSourceDirection.NONE );
        dataRenderingProperties.setShadingHeightMultiplier( 0 );
        dataRenderingProperties.setDataSmoothing( DataSmoothing.NONE );
        dataRenderingProperties.setSampleStep( 0.6d );
    }
}

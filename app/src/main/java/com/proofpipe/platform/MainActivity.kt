package com.proofpipe.platform

import com.pico.spatial.ui.platform.stub.SpatialLaunchActivity

/**
 * Launch activity for the spatial app. Extending SpatialLaunchActivity
 * is required by the PICO Spatial SDK: PICO OS reads the windowcontainer
 * meta-data in AndroidManifest.xml and renders mainApp's
 * DefaultWindowContainer into the spatial window.
 */
class MainActivity : SpatialLaunchActivity()

package com.ridepilot.navtest;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.google.android.libraries.navigation.NavigationApi;
import com.google.android.libraries.navigation.NavigationFragment;
import com.google.android.libraries.navigation.Navigator;

public final class NavTestActivity extends AppCompatActivity {
 private static final String TAG="RidePilotNativeTest";
 private static final int REQUEST_LOCATION=50;
 private TextView status;
 private boolean initializing=false;
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
  setContentView(R.layout.activity_nav_test);
  status=findViewById(R.id.status);
  findViewById(R.id.retry).setOnClickListener(v->initialize());
  initialize();
 }
 private void show(String text){Log.i(TAG,text);runOnUiThread(()->status.setText(text));}
 private void initialize(){
  if(initializing)return;
  if(ContextCompat.checkSelfPermission(this,Manifest.permission.ACCESS_FINE_LOCATION)!=PackageManager.PERMISSION_GRANTED){
   show("Grant location permission, then tap Retry");
   ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.ACCESS_FINE_LOCATION},REQUEST_LOCATION);
   return;
  }
  initializing=true;
  show("Native SDK: initializing. If a Google terms dialog appears, acknowledge it.");
  NavigationApi.getNavigator(this,new NavigationApi.NavigatorListener(){
   @Override public void onNavigatorReady(@NonNull Navigator navigator){
    initializing=false;
    show("SUCCESS: Native Navigator ready. Map should render below.");
    NavigationFragment fragment=(NavigationFragment)getSupportFragmentManager().findFragmentById(R.id.navigation_fragment);
    if(fragment==null)show("Navigator ready, but NavigationFragment is missing");
   }
   @Override public void onError(@NavigationApi.ErrorCode int code){
    initializing=false;
    String reason;
    switch(code){
     case NavigationApi.ErrorCode.TERMS_NOT_ACCEPTED:reason="TERMS_NOT_ACCEPTED";break;
     case NavigationApi.ErrorCode.NOT_AUTHORIZED:reason="NOT_AUTHORIZED: check key, package and signing SHA-1";break;
     case NavigationApi.ErrorCode.NETWORK_ERROR:reason="NETWORK_ERROR";break;
     case NavigationApi.ErrorCode.LOCATION_PERMISSION_MISSING:reason="LOCATION_PERMISSION_MISSING";break;
     default:reason="SDK error code "+code;
    }
    show("Native SDK error: "+reason+". Tap Retry after checking settings.");
   }
  });
 }
 @Override public void onRequestPermissionsResult(int requestCode,@NonNull String[] permissions,@NonNull int[] grants){
  super.onRequestPermissionsResult(requestCode,permissions,grants);
  if(requestCode==REQUEST_LOCATION && grants.length>0 && grants[0]==PackageManager.PERMISSION_GRANTED)initialize();
 }
}

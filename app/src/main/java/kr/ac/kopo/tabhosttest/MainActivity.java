package kr.ac.kopo.tabhosttest;

import android.app.TabActivity;
import android.os.Bundle;
import android.widget.TabHost;
import android.widget.TabHost.TabSpec;

@SuppressWarnings("deprecation")
public class MainActivity extends TabActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TabHost tabHost = getTabHost();

        TabSpec tabSpec1 = tabHost.newTabSpec("ANIMAL1").setIndicator("피카츄");
        tabSpec1.setContent(R.id.img01);
        tabHost.addTab(tabSpec1);

        TabSpec tabSpec2 = tabHost.newTabSpec("ANIMAL2").setIndicator("파이리");
        tabSpec2.setContent(R.id.img02);
        tabHost.addTab(tabSpec2);

        TabSpec tabSpec3 = tabHost.newTabSpec("ANIMAL3").setIndicator("꼬부기");
        tabSpec3.setContent(R.id.img03);
        tabHost.addTab(tabSpec3);

        TabSpec tabSpec4 = tabHost.newTabSpec("ANIMAL4").setIndicator("이상해씨");
        tabSpec4.setContent(R.id.img04);
        tabHost.addTab(tabSpec4);

        tabHost.setCurrentTab(0);
    }
}
package com.example.lajki;

import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ImageView obraz;
    private Button polub;
    private ImageButton nastepny;
    private ImageButton poprzedni;
    private TextView liczbaPolubien;
    private ArrayList<Zbiur> Lista = new ArrayList<>();
    private int Aktualnyobraz = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        Lista.add(new Zbiur(
                R.drawable.kusza ,0 , R.color.pomarancz
        ));

        Lista.add(new Zbiur(
                R.drawable.fang,0 , R.color.szary
        ));

        Lista.add(new Zbiur(
                R.drawable.bloodletter,0 ,R.color.pomarancz
        ));

        Lista.add(new Zbiur(
                R.drawable.natuchga,0 , R.color.niebieski
        ));
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        obraz = findViewById(R.id.imageView2);
        polub = findViewById(R.id.button);
        liczbaPolubien = findViewById(R.id.textView);
        nastepny = findViewById(R.id.nastepny);
        poprzedni = findViewById(R.id.poprzedni);

        if(savedInstanceState != null){
            Aktualnyobraz = savedInstanceState.getInt("Aktualnyobraz");
            liczbaPolubien.setText("Liczba polubień: "+Lista.get(Aktualnyobraz).getLiczbaPolubien());
            obraz.setImageResource(Lista.get(Aktualnyobraz).getZdjecie());
        }

        polub.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        polubianie();
                    }
                }
        );
        nastepny.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if(Aktualnyobraz!=3) {
                            Aktualnyobraz++;
                            ustaw();
                        }
                    }
                }
        );
        poprzedni.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if(Aktualnyobraz!=0) {
                            Aktualnyobraz--;
                            ustaw();
                        }
                    }
                }
        );
    }
    public void polubianie(){
        Lista.get(Aktualnyobraz).setLiczbaPolubien(Lista.get(Aktualnyobraz).getLiczbaPolubien()+1);
        liczbaPolubien.setText("Liczba polubień: "+Lista.get(Aktualnyobraz).getLiczbaPolubien());
    }
    public void ustaw(){
        obraz.setImageResource(Lista.get(Aktualnyobraz).getZdjecie());
        liczbaPolubien.setText("Liczba polubień: "+Lista.get(Aktualnyobraz).getLiczbaPolubien());
    }

   @Override
   public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("Aktualnyobraz" , Aktualnyobraz);
    }
}
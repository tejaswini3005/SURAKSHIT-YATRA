package com.dass.dassapp;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
public class CallsFragment extends Fragment
{
    private Button playButton1, playButton2;
    private TextView podcastTitle;
    private TextView podcastTitle2;
    private SeekBar seekBar, seekBar2;
    private MediaPlayer mediaPlayer1, mediaPlayer2;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState)
    {
        return inflater.inflate(R.layout.fragment_calls, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        playButton1 = view.findViewById(R.id.playButton1);
        podcastTitle = view.findViewById(R.id.podcastTitle);
        seekBar = view.findViewById(R.id.seekBar);
        TextView textView = getView().findViewById(R.id.podcastTitle);
        textView = getView().findViewById(R.id.podcastTitle2);
        playButton2 = view.findViewById(R.id.playButton2);
        podcastTitle2 = view.findViewById(R.id.podcastTitle2);
        seekBar2 = view.findViewById(R.id.seekBar2);
        podcastTitle.setText("Listen Podcast in English");
        podcastTitle2.setText("Listen Podcast in Hindi");
        mediaPlayer1 = MediaPlayer.create(requireContext(), R.raw.english_podcast);
        mediaPlayer2 = MediaPlayer.create(requireContext(), R.raw.hindi_podcast);

        playButton1.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {
                handlePlayButtonClick(mediaPlayer1, playButton1);
            }
        });

        playButton2.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {
                handlePlayButtonClick(mediaPlayer2, playButton2);
            }
        });

        initializeSeekBar(mediaPlayer1, seekBar, playButton1);
        initializeSeekBar(mediaPlayer2, seekBar2, playButton2);
    }
    @Override
    public void onDestroy()
    {
        super.onDestroy();
        releaseMediaPlayer(mediaPlayer1);
        releaseMediaPlayer(mediaPlayer2);
    }
    private void handlePlayButtonClick(MediaPlayer mediaPlayer, Button playButton)
    {
        if (mediaPlayer.isPlaying())
        {
            mediaPlayer.pause();
            playButton.setText("Play");
        }
        else
        {
            mediaPlayer.start();
            playButton.setText("Pause");
        }
    }

    private void initializeSeekBar(MediaPlayer mediaPlayer, SeekBar seekBar, Button playButton)
    {
        seekBar.setMax(mediaPlayer.getDuration());
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener()
        {
            @Override
            public void onCompletion(MediaPlayer mp)
            {
                playButton.setText("Play");
                seekBar.setProgress(0);
            }
        });

        mediaPlayer.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener()
        {
            @Override
            public void onSeekComplete(MediaPlayer mp)
            {
                seekBar.setProgress(mp.getCurrentPosition());
            }
        });

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener()
        {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser)
            {
                if (fromUser)
                {
                    mediaPlayer.seekTo(progress);
                }
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }
    private void releaseMediaPlayer(MediaPlayer mediaPlayer)
    {
        if (mediaPlayer != null)
        {
            mediaPlayer.release();
        }
    }
}


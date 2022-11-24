package com.projects.myLibraryPdf.ui.downloads;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

public class DownloadsViewModelFactory implements ViewModelProvider.Factory {
    private Context context;

    DownloadsViewModelFactory(Context context) {
        this.context = context;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if(modelClass.isAssignableFrom(DownloadsViewModel.class))
            return (T) new DownloadsViewModel(context);
        return null;
    }
}

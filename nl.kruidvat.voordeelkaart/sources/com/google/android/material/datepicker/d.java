package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.Collection;

/* JADX INFO: compiled from: DateSelector.java */
/* JADX INFO: loaded from: classes4.dex */
public interface d<S> extends Parcelable {
    @NonNull
    String F(Context context);

    @NonNull
    Collection<n7.c<Long, Long>> G();

    @NonNull
    View P(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, @NonNull a aVar, @NonNull s<S> sVar);

    boolean T();

    @NonNull
    Collection<Long> U();

    S W();

    void c0(long j11);

    @NonNull
    String p(@NonNull Context context);

    int r(Context context);
}

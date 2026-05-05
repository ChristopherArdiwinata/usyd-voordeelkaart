package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: PickerFragment.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class t<S> extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final LinkedHashSet<s<S>> f17656a = new LinkedHashSet<>();

    t() {
    }

    boolean t(s<S> sVar) {
        return this.f17656a.add(sVar);
    }

    void u() {
        this.f17656a.clear();
    }
}

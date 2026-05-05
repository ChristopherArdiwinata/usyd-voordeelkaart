package androidx.core.view;

import android.os.Build;
import android.view.ScrollFeedbackProvider;
import android.view.View;

/* JADX INFO: compiled from: ScrollFeedbackProviderCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f6626a;

    /* JADX INFO: compiled from: ScrollFeedbackProviderCompat.java */
    private static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ScrollFeedbackProvider f6627a;

        b(View view) {
            this.f6627a = ScrollFeedbackProvider.createProvider(view);
        }

        @Override // androidx.core.view.f0.d
        public void onScrollLimit(int i11, int i12, int i13, boolean z11) {
            this.f6627a.onScrollLimit(i11, i12, i13, z11);
        }

        @Override // androidx.core.view.f0.d
        public void onScrollProgress(int i11, int i12, int i13, int i14) {
            this.f6627a.onScrollProgress(i11, i12, i13, i14);
        }
    }

    /* JADX INFO: compiled from: ScrollFeedbackProviderCompat.java */
    private interface d {
        void onScrollLimit(int i11, int i12, int i13, boolean z11);

        void onScrollProgress(int i11, int i12, int i13, int i14);
    }

    private f0(View view) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f6626a = new b(view);
        } else {
            this.f6626a = new c();
        }
    }

    public static f0 a(View view) {
        return new f0(view);
    }

    public void b(int i11, int i12, int i13, boolean z11) {
        this.f6626a.onScrollLimit(i11, i12, i13, z11);
    }

    public void c(int i11, int i12, int i13, int i14) {
        this.f6626a.onScrollProgress(i11, i12, i13, i14);
    }

    /* JADX INFO: compiled from: ScrollFeedbackProviderCompat.java */
    private static class c implements d {
        private c() {
        }

        @Override // androidx.core.view.f0.d
        public void onScrollLimit(int i11, int i12, int i13, boolean z11) {
        }

        @Override // androidx.core.view.f0.d
        public void onScrollProgress(int i11, int i12, int i13, int i14) {
        }
    }
}

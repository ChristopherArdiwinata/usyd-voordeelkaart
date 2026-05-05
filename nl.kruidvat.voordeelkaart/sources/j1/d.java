package j1;

import android.util.Size;
import java.util.Comparator;

/* JADX INFO: compiled from: CompareSizesByArea.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Comparator<Size> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f40875a;

    public d() {
        this(false);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Size size, Size size2) {
        int iSignum = Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
        return this.f40875a ? iSignum * (-1) : iSignum;
    }

    public d(boolean z11) {
        this.f40875a = z11;
    }
}

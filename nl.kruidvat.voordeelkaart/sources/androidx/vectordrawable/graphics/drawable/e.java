package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: compiled from: AnimatorInflaterCompat.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {
    public static Animator a(Context context, int i11) throws Resources.NotFoundException {
        return AnimatorInflater.loadAnimator(context, i11);
    }
}

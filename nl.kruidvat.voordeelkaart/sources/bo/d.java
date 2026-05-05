package bo;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: DrawableImageViewTarget.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends e<Drawable> {
    public d(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // bo.e
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void q(Drawable drawable) {
        ((ImageView) this.f10616a).setImageDrawable(drawable);
    }
}

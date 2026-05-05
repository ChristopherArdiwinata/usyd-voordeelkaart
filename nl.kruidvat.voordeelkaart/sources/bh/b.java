package bh;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import ol.c0;
import ol.f;
import ol.h;
import xg.i;

/* JADX INFO: compiled from: GiftCardViewProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u0005\u0010\f¨\u0006\u000e"}, d2 = {"Lbh/b;", "Lol/f;", "<init>", "()V", "Lol/c0;", "a", "Lol/c0;", "b", "()Lol/c0;", "viewProvider", "", "I", "()I", "buttonTextResId", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c0 viewProvider = d.f10418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int buttonTextResId = i.f87412c;

    @Override // ol.f
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getButtonTextResId() {
        return this.buttonTextResId;
    }

    @Override // ol.j
    /* JADX INFO: renamed from: b, reason: from getter */
    public c0 getViewProvider() {
        return this.viewProvider;
    }

    @Override // ol.f
    public h c() {
        return f.b.a(this);
    }
}

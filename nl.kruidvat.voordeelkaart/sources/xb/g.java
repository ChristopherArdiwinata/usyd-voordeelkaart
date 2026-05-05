package xb;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.adyen.threeds2.R;
import kotlin.InterfaceC2414l;
import kotlin.Metadata;
import lc.SuccessResult;
import xb.e;
import y60.b;

/* JADX INFO: compiled from: AsyncImagePainter.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001\b\u001a)\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\u000b"}, d2 = {"Lxb/e$c;", "previous", "current", "Ll5/l;", "contentScale", "Lxb/k;", "a", "(Lxb/e$c;Lxb/e$c;Ll5/l;)Lxb/k;", "xb/g$a", "Lxb/g$a;", "FakeTransitionTarget", "coil-compose-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f86543a = new a();

    /* JADX INFO: compiled from: AsyncImagePainter.android.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"xb/g$a", "Lrc/e;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Landroid/graphics/drawable/Drawable;", "d", "()Landroid/graphics/drawable/Drawable;", "drawable", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements rc.e {
        a() {
        }

        @Override // rc.e
        public Drawable d() {
            return null;
        }

        @Override // rc.e
        public View getView() {
            throw new UnsupportedOperationException();
        }
    }

    public static final k a(e.c cVar, e.c cVar2, InterfaceC2414l interfaceC2414l) {
        lc.i result;
        if (!(cVar2 instanceof e.c.Success)) {
            if (cVar2 instanceof e.c.Error) {
                result = ((e.c.Error) cVar2).getResult();
            }
            return null;
        }
        result = ((e.c.Success) cVar2).getResult();
        rc.d dVarA = lc.h.l(result.getRequest()).a(f86543a, result);
        if (dVarA instanceof rc.b) {
            z4.c painter = cVar instanceof e.c.Loading ? cVar.getPainter() : null;
            z4.c painter2 = cVar2.getPainter();
            b.Companion companion = y60.b.INSTANCE;
            rc.b bVar = (rc.b) dVarA;
            return new k(painter, painter2, interfaceC2414l, y60.d.C(bVar.getDurationMillis(), y60.e.MILLISECONDS), null, ((result instanceof SuccessResult) && ((SuccessResult) result).getIsPlaceholderCached()) ? false : true, bVar.getPreferExactIntrinsicSize(), 16, null);
        }
        return null;
    }
}

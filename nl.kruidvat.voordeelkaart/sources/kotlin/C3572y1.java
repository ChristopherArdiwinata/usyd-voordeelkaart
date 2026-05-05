package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.e;
import l6.l;
import l6.u;
import v4.e4;
import v4.m3;
import v4.q3;
import v4.x0;

/* JADX INFO: renamed from: v3.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lv3/y1;", "Lv4/e4;", "Ll6/l;", "caretSize", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lu4/k;", "size", "Ll6/u;", "layoutDirection", "Ll6/e;", "density", "Lv4/m3;", "a", "(JLl6/u;Ll6/e;)Lv4/m3;", "J", "getCaretSize-MYxV2XQ", "()J", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3572y1 implements e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long caretSize;

    public /* synthetic */ C3572y1(long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11);
    }

    @Override // v4.e4
    public m3 a(long size, u layoutDirection, e density) {
        q3 q3VarA = x0.a();
        float fO1 = density.O1(l.j(this.caretSize));
        float fO12 = density.O1(l.i(this.caretSize));
        q3VarA.a(0.0f, 0.0f);
        float f11 = 2;
        q3VarA.d(fO1 / f11, 0.0f);
        q3VarA.d(0.0f, fO12);
        q3VarA.d((-fO1) / f11, 0.0f);
        q3VarA.close();
        return new m3.a(q3VarA);
    }

    private C3572y1(long j11) {
        this.caretSize = j11;
    }
}

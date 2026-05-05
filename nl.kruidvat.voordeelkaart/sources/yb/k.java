package yb;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2414l;
import kotlin.Metadata;
import v4.s1;

/* JADX INFO: compiled from: ContentPainterModifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lyb/k;", "Lyb/b;", "Lz4/c;", "painter", "Lo4/e;", "alignment", "Ll5/l;", "contentScale", "", "alpha", "Lv4/s1;", "colorFilter", "", "clipToBounds", "", "contentDescription", "<init>", "(Lz4/c;Lo4/e;Ll5/l;FLv4/s1;ZLjava/lang/String;)V", "C", "Lz4/c;", "d3", "()Lz4/c;", "l3", "(Lz4/c;)V", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k extends b {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private z4.c painter;

    public k(z4.c cVar, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, boolean z11, String str) {
        super(eVar, interfaceC2414l, f11, s1Var, z11, str, null);
        this.painter = cVar;
    }

    @Override // yb.b
    /* JADX INFO: renamed from: d3, reason: from getter */
    public z4.c getPainter() {
        return this.painter;
    }

    public void l3(z4.c cVar) {
        this.painter = cVar;
    }
}

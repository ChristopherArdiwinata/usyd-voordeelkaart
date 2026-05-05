package kotlin;

import android.net.Uri;
import com.adyen.threeds2.R;
import java.io.File;
import java.util.List;
import k4.v;
import k4.z;
import kotlin.AbstractC2479h;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import v2.z0;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: n10.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VerticalPdfReaderState.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Ln10/i;", "Ln10/g;", "Ln10/h;", "resource", "", "isZoomEnable", "isAccessibleEnable", "<init>", "(Ln10/h;ZZ)V", "Lv2/z0;", "<set-?>", "j", "Lv2/z0;", "v", "()Lv2/z0;", "lazyState", "k", "c", "bouquet_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2480i extends AbstractC2478g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f50436l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final v<C2480i, ?> f50437m = k4.b.b(a.f50439b, b.f50440b);

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private z0 lazyState;

    /* JADX INFO: renamed from: n10.i$a */
    /* JADX INFO: compiled from: VerticalPdfReaderState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lk4/z;", "Ln10/i;", "it", "", "", "a", "(Lk4/z;Ln10/i;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
    static final class a extends u implements p<z, C2480i, List<? extends Object>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f50439b = new a();

        a() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Object> invoke(z listSaver, C2480i it) {
            AbstractC2479h resource;
            s.i(listSaver, "$this$listSaver");
            s.i(it, "it");
            File fileC = it.c();
            if (fileC != null) {
                Uri uriFromFile = Uri.fromFile(fileC);
                s.h(uriFromFile, "fromFile(this)");
                resource = new AbstractC2479h.Local(uriFromFile);
            } else {
                resource = it.getResource();
            }
            return kotlin.collections.u.q(resource, Boolean.valueOf(it.n()), Boolean.valueOf(it.getIsAccessibleEnable()), Integer.valueOf(it.getLazyState().x()), Integer.valueOf(it.getLazyState().y()));
        }
    }

    /* JADX INFO: renamed from: n10.i$b */
    /* JADX INFO: compiled from: VerticalPdfReaderState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "it", "Ln10/i;", "a", "(Ljava/util/List;)Ln10/i;"}, k = 3, mv = {1, 8, 0})
    static final class b extends u implements l<List<? extends Object>, C2480i> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f50440b = new b();

        b() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2480i invoke(List<? extends Object> it) {
            s.i(it, "it");
            Object obj = it.get(0);
            s.g(obj, "null cannot be cast to non-null type com.rizzi.bouquet.ResourceType");
            Object obj2 = it.get(1);
            s.g(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            Object obj3 = it.get(2);
            s.g(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            C2480i c2480i = new C2480i((AbstractC2479h) obj, zBooleanValue, ((Boolean) obj3).booleanValue());
            Object obj4 = it.get(3);
            s.g(obj4, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj4).intValue();
            Object obj5 = it.get(4);
            s.g(obj5, "null cannot be cast to non-null type kotlin.Int");
            c2480i.lazyState = new z0(iIntValue, ((Integer) obj5).intValue());
            return c2480i;
        }
    }

    public /* synthetic */ C2480i(AbstractC2479h abstractC2479h, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC2479h, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? false : z12);
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final z0 getLazyState() {
        return this.lazyState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2480i(AbstractC2479h resource, boolean z11, boolean z12) {
        super(resource, z11, z12);
        s.i(resource, "resource");
        this.lazyState = new z0(0, 0, 3, null);
    }
}

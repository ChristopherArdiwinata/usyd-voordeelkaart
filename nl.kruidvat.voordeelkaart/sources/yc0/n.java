package yc0;

import androidx.view.d1;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfCMSParagraphComponent;
import f70.o0;
import i70.b0;
import i70.p0;
import i70.r0;
import java.util.Comparator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: DonateDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lyc0/n;", "Landroidx/lifecycle/d1;", "Lna0/j;", "componentsRepository", "<init>", "(Lna0/j;)V", "", "urlLink", "Ll30/j0;", "v", "(Ljava/lang/String;)V", "Lcom/ovolab/aswgandalf/model/GandalfCMSParagraphComponent;", "paragraph", "y", "(Lcom/ovolab/aswgandalf/model/GandalfCMSParagraphComponent;)Ljava/lang/String;", "b", "Lna0/j;", "Li70/b0;", "Lyc0/u;", "c", "Li70/b0;", "_uiState", "Li70/p0;", "d", "Li70/p0;", "w", "()Li70/p0;", "uiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n extends d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final na0.j componentsRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final b0<DonateUiState> _uiState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p0<DonateUiState> uiState;

    /* JADX INFO: compiled from: DonateDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.donate.DonateDetailViewModel$getDonateComponent$1", f = "DonateDetailViewModel.kt", l = {32, 64}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f90450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f90451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f90452c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f90453d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f90454e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f90455f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f90456g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private /* synthetic */ Object f90457h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f90459j;

        /* JADX INFO: renamed from: yc0.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1323a<T> implements Comparator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Map f90460a;

            public C1323a(Map map) {
                this.f90460a = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                return o30.a.e((Integer) this.f90460a.get(((GandalfCMSParagraphComponent) t11).getUid()), (Integer) this.f90460a.get(((GandalfCMSParagraphComponent) t12).getUid()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f90459j = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = n.this.new a(this.f90459j, continuation);
            aVar.f90457h = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:92:0x0246, code lost:
        
            if (r0 == r7) goto L93;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            /*
                Method dump skipped, instruction units count: 809
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: yc0.n.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public n(na0.j componentsRepository) {
        kotlin.jvm.internal.s.i(componentsRepository, "componentsRepository");
        this.componentsRepository = componentsRepository;
        b0<DonateUiState> b0VarA = r0.a(new DonateUiState(false, null, null, null, null, null, 63, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
    }

    public final void v(String urlLink) {
        kotlin.jvm.internal.s.i(urlLink, "urlLink");
        f70.k.d(e1.a(this), f70.e1.a(), null, new a(urlLink, null), 2, null);
    }

    public final p0<DonateUiState> w() {
        return this.uiState;
    }

    public final String y(GandalfCMSParagraphComponent paragraph) {
        kotlin.jvm.internal.s.i(paragraph, "paragraph");
        String content = paragraph.getContent();
        if (content == null) {
            return null;
        }
        org.jsoup.nodes.f fVarC = yi0.a.c(content);
        kotlin.jvm.internal.s.h(fVarC, "parse(...)");
        cj0.d dVarQ1 = fVarC.q1("a.button");
        kotlin.jvm.internal.s.h(dVarQ1, "select(...)");
        org.jsoup.nodes.m mVar = (org.jsoup.nodes.m) kotlin.collections.u.u0(dVarQ1);
        if (mVar != null) {
            return mVar.c("href");
        }
        return null;
    }
}

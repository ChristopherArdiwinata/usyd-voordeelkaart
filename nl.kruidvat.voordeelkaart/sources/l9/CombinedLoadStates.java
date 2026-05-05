package l9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: l9.i, reason: from toString */
/* JADX INFO: compiled from: CombinedLoadStates.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u0019\u0010\u001dR\u0017\u0010!\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010#\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010 ¨\u0006$"}, d2 = {"Ll9/i;", "", "Ll9/w;", "refresh", "prepend", "append", "Ll9/x;", "source", "mediator", "<init>", "(Ll9/w;Ll9/w;Ll9/w;Ll9/x;Ll9/x;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ll9/w;", "d", "()Ll9/w;", "b", "c", "Ll9/x;", "e", "()Ll9/x;", "f", "Z", "()Z", "isIdle", "g", "hasError", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CombinedLoadStates {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final w refresh;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final w prepend;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final w append;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final LoadStates source;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final LoadStates mediator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean isIdle;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean hasError;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CombinedLoadStates(l9.w r2, l9.w r3, l9.w r4, l9.LoadStates r5, l9.LoadStates r6) {
        /*
            r1 = this;
            java.lang.String r0 = "refresh"
            kotlin.jvm.internal.s.i(r2, r0)
            java.lang.String r0 = "prepend"
            kotlin.jvm.internal.s.i(r3, r0)
            java.lang.String r0 = "append"
            kotlin.jvm.internal.s.i(r4, r0)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.s.i(r5, r0)
            r1.<init>()
            r1.refresh = r2
            r1.prepend = r3
            r1.append = r4
            r1.source = r5
            r1.mediator = r6
            boolean r2 = r5.getIsIdle()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L35
            if (r6 == 0) goto L30
            boolean r2 = r6.getIsIdle()
            goto L31
        L30:
            r2 = r4
        L31:
            if (r2 == 0) goto L35
            r2 = r4
            goto L36
        L35:
            r2 = r3
        L36:
            r1.isIdle = r2
            boolean r2 = r5.getHasError()
            if (r2 != 0) goto L48
            if (r6 == 0) goto L45
            boolean r2 = r6.getHasError()
            goto L46
        L45:
            r2 = r3
        L46:
            if (r2 == 0) goto L49
        L48:
            r3 = r4
        L49:
            r1.hasError = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.CombinedLoadStates.<init>(l9.w, l9.w, l9.w, l9.x, l9.x):void");
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final w getAppend() {
        return this.append;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final LoadStates getMediator() {
        return this.mediator;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final w getPrepend() {
        return this.prepend;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final w getRefresh() {
        return this.refresh;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final LoadStates getSource() {
        return this.source;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || CombinedLoadStates.class != other.getClass()) {
            return false;
        }
        CombinedLoadStates combinedLoadStates = (CombinedLoadStates) other;
        return kotlin.jvm.internal.s.e(this.refresh, combinedLoadStates.refresh) && kotlin.jvm.internal.s.e(this.prepend, combinedLoadStates.prepend) && kotlin.jvm.internal.s.e(this.append, combinedLoadStates.append) && kotlin.jvm.internal.s.e(this.source, combinedLoadStates.source) && kotlin.jvm.internal.s.e(this.mediator, combinedLoadStates.mediator);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsIdle() {
        return this.isIdle;
    }

    public int hashCode() {
        int iHashCode = ((((((this.refresh.hashCode() * 31) + this.prepend.hashCode()) * 31) + this.append.hashCode()) * 31) + this.source.hashCode()) * 31;
        LoadStates loadStates = this.mediator;
        return iHashCode + (loadStates != null ? loadStates.hashCode() : 0);
    }

    public String toString() {
        return "CombinedLoadStates(refresh=" + this.refresh + ", prepend=" + this.prepend + ", append=" + this.append + ", source=" + this.source + ", mediator=" + this.mediator + ')';
    }

    public /* synthetic */ CombinedLoadStates(w wVar, w wVar2, w wVar3, LoadStates loadStates, LoadStates loadStates2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(wVar, wVar2, wVar3, loadStates, (i11 & 16) != 0 ? null : loadStates2);
    }
}

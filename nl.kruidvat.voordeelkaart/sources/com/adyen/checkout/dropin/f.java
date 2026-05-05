package com.adyen.checkout.dropin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import tk.SessionPaymentResult;

/* JADX INFO: compiled from: DropInServiceResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/adyen/checkout/dropin/f;", "Leg/c;", "<init>", "()V", "a", "b", "c", "Lcom/adyen/checkout/dropin/f$a;", "Lcom/adyen/checkout/dropin/f$b;", "Lcom/adyen/checkout/dropin/f$c;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class f extends eg.c {

    /* JADX INFO: compiled from: DropInServiceResult.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/adyen/checkout/dropin/f$a;", "Lcom/adyen/checkout/dropin/f;", "Ltk/d;", "result", "<init>", "(Ltk/d;)V", "a", "Ltk/d;", "d", "()Ltk/d;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SessionPaymentResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SessionPaymentResult result) {
            super(null);
            s.i(result, "result");
            this.result = result;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final SessionPaymentResult getResult() {
            return this.result;
        }
    }

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.f$b, reason: from toString */
    /* JADX INFO: compiled from: DropInServiceResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/adyen/checkout/dropin/f$b;", "Lcom/adyen/checkout/dropin/f;", "", "sessionData", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class SessionDataChanged extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String sessionData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionDataChanged(String sessionData) {
            super(null);
            s.i(sessionData, "sessionData");
            this.sessionData = sessionData;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSessionData() {
            return this.sessionData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SessionDataChanged) && s.e(this.sessionData, ((SessionDataChanged) other).sessionData);
        }

        public int hashCode() {
            return this.sessionData.hashCode();
        }

        public String toString() {
            return "SessionDataChanged(sessionData=" + this.sessionData + ")";
        }
    }

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.f$c, reason: from toString */
    /* JADX INFO: compiled from: DropInServiceResult.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/adyen/checkout/dropin/f$c;", "Lcom/adyen/checkout/dropin/f;", "", "isFlowTakenOver", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "d", "()Z", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class SessionTakenOverUpdated extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isFlowTakenOver;

        public SessionTakenOverUpdated(boolean z11) {
            super(null);
            this.isFlowTakenOver = z11;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getIsFlowTakenOver() {
            return this.isFlowTakenOver;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SessionTakenOverUpdated) && this.isFlowTakenOver == ((SessionTakenOverUpdated) other).isFlowTakenOver;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isFlowTakenOver);
        }

        public String toString() {
            return "SessionTakenOverUpdated(isFlowTakenOver=" + this.isFlowTakenOver + ")";
        }
    }

    public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private f() {
        super(null);
    }
}

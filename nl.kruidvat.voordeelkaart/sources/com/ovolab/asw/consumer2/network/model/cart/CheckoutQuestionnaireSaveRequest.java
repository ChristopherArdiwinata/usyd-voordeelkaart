package com.ovolab.asw.consumer2.network.model.cart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CheckoutQuestionnaireSaveRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J*\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0010J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0014¨\u0006$"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/cart/CheckoutQuestionnaireSaveRequest;", "Landroid/os/Parcelable;", "", "", "entryNumbers", "Lcom/ovolab/asw/consumer2/network/model/cart/QuestionAnswer;", "questionAnswer", "<init>", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/cart/QuestionAnswer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/cart/QuestionAnswer;", "copy", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/cart/QuestionAnswer;)Lcom/ovolab/asw/consumer2/network/model/cart/CheckoutQuestionnaireSaveRequest;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getEntryNumbers", "Lcom/ovolab/asw/consumer2/network/model/cart/QuestionAnswer;", "getQuestionAnswer", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CheckoutQuestionnaireSaveRequest implements Parcelable {
    public static final Parcelable.Creator<CheckoutQuestionnaireSaveRequest> CREATOR = new Creator();
    private final List<Integer> entryNumbers;
    private final QuestionAnswer questionAnswer;

    /* JADX INFO: compiled from: CheckoutQuestionnaireSaveRequest.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<CheckoutQuestionnaireSaveRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CheckoutQuestionnaireSaveRequest createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(Integer.valueOf(parcel.readInt()));
            }
            return new CheckoutQuestionnaireSaveRequest(arrayList, QuestionAnswer.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CheckoutQuestionnaireSaveRequest[] newArray(int i11) {
            return new CheckoutQuestionnaireSaveRequest[i11];
        }
    }

    public CheckoutQuestionnaireSaveRequest(List<Integer> entryNumbers, QuestionAnswer questionAnswer) {
        s.i(entryNumbers, "entryNumbers");
        s.i(questionAnswer, "questionAnswer");
        this.entryNumbers = entryNumbers;
        this.questionAnswer = questionAnswer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckoutQuestionnaireSaveRequest copy$default(CheckoutQuestionnaireSaveRequest checkoutQuestionnaireSaveRequest, List list, QuestionAnswer questionAnswer, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = checkoutQuestionnaireSaveRequest.entryNumbers;
        }
        if ((i11 & 2) != 0) {
            questionAnswer = checkoutQuestionnaireSaveRequest.questionAnswer;
        }
        return checkoutQuestionnaireSaveRequest.copy(list, questionAnswer);
    }

    public final List<Integer> component1() {
        return this.entryNumbers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final QuestionAnswer getQuestionAnswer() {
        return this.questionAnswer;
    }

    public final CheckoutQuestionnaireSaveRequest copy(List<Integer> entryNumbers, QuestionAnswer questionAnswer) {
        s.i(entryNumbers, "entryNumbers");
        s.i(questionAnswer, "questionAnswer");
        return new CheckoutQuestionnaireSaveRequest(entryNumbers, questionAnswer);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutQuestionnaireSaveRequest)) {
            return false;
        }
        CheckoutQuestionnaireSaveRequest checkoutQuestionnaireSaveRequest = (CheckoutQuestionnaireSaveRequest) other;
        return s.e(this.entryNumbers, checkoutQuestionnaireSaveRequest.entryNumbers) && s.e(this.questionAnswer, checkoutQuestionnaireSaveRequest.questionAnswer);
    }

    public final List<Integer> getEntryNumbers() {
        return this.entryNumbers;
    }

    public final QuestionAnswer getQuestionAnswer() {
        return this.questionAnswer;
    }

    public int hashCode() {
        return (this.entryNumbers.hashCode() * 31) + this.questionAnswer.hashCode();
    }

    public String toString() {
        return "CheckoutQuestionnaireSaveRequest(entryNumbers=" + this.entryNumbers + ", questionAnswer=" + this.questionAnswer + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<Integer> list = this.entryNumbers;
        dest.writeInt(list.size());
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            dest.writeInt(it.next().intValue());
        }
        this.questionAnswer.writeToParcel(dest, flags);
    }
}

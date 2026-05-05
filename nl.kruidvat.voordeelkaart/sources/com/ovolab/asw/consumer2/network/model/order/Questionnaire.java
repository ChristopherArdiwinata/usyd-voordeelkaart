package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Questionnaire.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000eJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/Questionnaire;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/order/QuestionAnswerEntry;", "questionAnswers", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/order/QuestionAnswerEntry;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/order/QuestionAnswerEntry;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/order/QuestionAnswerEntry;)Lcom/ovolab/asw/consumer2/network/model/order/Questionnaire;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/order/QuestionAnswerEntry;", "getQuestionAnswers", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Questionnaire implements Parcelable {
    public static final Parcelable.Creator<Questionnaire> CREATOR = new Creator();
    private final QuestionAnswerEntry questionAnswers;

    /* JADX INFO: compiled from: Questionnaire.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Questionnaire> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Questionnaire createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new Questionnaire(parcel.readInt() == 0 ? null : QuestionAnswerEntry.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Questionnaire[] newArray(int i11) {
            return new Questionnaire[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Questionnaire() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Questionnaire copy$default(Questionnaire questionnaire, QuestionAnswerEntry questionAnswerEntry, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            questionAnswerEntry = questionnaire.questionAnswers;
        }
        return questionnaire.copy(questionAnswerEntry);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuestionAnswerEntry getQuestionAnswers() {
        return this.questionAnswers;
    }

    public final Questionnaire copy(QuestionAnswerEntry questionAnswers) {
        return new Questionnaire(questionAnswers);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Questionnaire) && s.e(this.questionAnswers, ((Questionnaire) other).questionAnswers);
    }

    public final QuestionAnswerEntry getQuestionAnswers() {
        return this.questionAnswers;
    }

    public int hashCode() {
        QuestionAnswerEntry questionAnswerEntry = this.questionAnswers;
        if (questionAnswerEntry == null) {
            return 0;
        }
        return questionAnswerEntry.hashCode();
    }

    public String toString() {
        return "Questionnaire(questionAnswers=" + this.questionAnswers + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        QuestionAnswerEntry questionAnswerEntry = this.questionAnswers;
        if (questionAnswerEntry == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            questionAnswerEntry.writeToParcel(dest, flags);
        }
    }

    public Questionnaire(QuestionAnswerEntry questionAnswerEntry) {
        this.questionAnswers = questionAnswerEntry;
    }

    public /* synthetic */ Questionnaire(QuestionAnswerEntry questionAnswerEntry, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : questionAnswerEntry);
    }
}

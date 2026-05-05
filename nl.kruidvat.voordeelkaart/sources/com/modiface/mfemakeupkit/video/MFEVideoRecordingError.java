package com.modiface.mfemakeupkit.video;

import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes4.dex */
public final class MFEVideoRecordingError extends Throwable {
    public final EnumSet<Consequence> consequences;

    public enum Consequence {
        SkippedVideoFrame,
        SkippedAudioFrame,
        NoAudio,
        RecordingFailed
    }

    MFEVideoRecordingError(Throwable th2, Consequence... consequenceArr) {
        super(getConsequenceString(consequenceArr), th2);
        if (consequenceArr.length <= 0) {
            this.consequences = EnumSet.noneOf(Consequence.class);
        } else {
            this.consequences = EnumSet.copyOf((Collection) Arrays.asList(consequenceArr));
        }
    }

    private static String getConsequenceString(Consequence... consequenceArr) {
        if (consequenceArr.length <= 0) {
            return "\n\tThis error has no consequence.";
        }
        StringBuilder sb2 = new StringBuilder("\n\tThis error has the following consequence(s):");
        for (Consequence consequence : consequenceArr) {
            if (consequence == null) {
                sb2.append("\n\t\t(null)");
            } else {
                int iOrdinal = consequence.ordinal();
                if (iOrdinal == 0) {
                    sb2.append("\n\t\ta video frame is skipped");
                } else if (iOrdinal == 1) {
                    sb2.append("\n\t\tan audio frame is skipped");
                } else if (iOrdinal == 2) {
                    sb2.append("\n\t\tno audio recorded");
                } else if (iOrdinal != 3) {
                    sb2.append("\n\t\t(unknown consequence)");
                } else {
                    sb2.append("\n\t\trecording failed");
                }
            }
        }
        return sb2.toString();
    }
}

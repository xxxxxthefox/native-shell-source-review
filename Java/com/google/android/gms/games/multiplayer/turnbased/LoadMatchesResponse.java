package com.google.android.gms.games.multiplayer.turnbased;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.games.internal.constants.TurnBasedMatchTurnStatus;
import com.google.android.gms.games.multiplayer.InvitationBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class LoadMatchesResponse {
    private final InvitationBuffer zzajV;
    private final TurnBasedMatchBuffer zzajW;
    private final TurnBasedMatchBuffer zzajX;
    private final TurnBasedMatchBuffer zzajY;

    public LoadMatchesResponse(Bundle matchData) {
        DataHolder dataHolderZza = zza(matchData, 0);
        if (dataHolderZza != null) {
            this.zzajV = new InvitationBuffer(dataHolderZza);
        } else {
            this.zzajV = null;
        }
        DataHolder dataHolderZza2 = zza(matchData, 1);
        if (dataHolderZza2 != null) {
            this.zzajW = new TurnBasedMatchBuffer(dataHolderZza2);
        } else {
            this.zzajW = null;
        }
        DataHolder dataHolderZza3 = zza(matchData, 2);
        if (dataHolderZza3 != null) {
            this.zzajX = new TurnBasedMatchBuffer(dataHolderZza3);
        } else {
            this.zzajX = null;
        }
        DataHolder dataHolderZza4 = zza(matchData, 3);
        if (dataHolderZza4 != null) {
            this.zzajY = new TurnBasedMatchBuffer(dataHolderZza4);
        } else {
            this.zzajY = null;
        }
    }

    private static DataHolder zza(Bundle bundle, int i) {
        String strZzeJ = TurnBasedMatchTurnStatus.zzeJ(i);
        if (bundle.containsKey(strZzeJ)) {
            return (DataHolder) bundle.getParcelable(strZzeJ);
        }
        return null;
    }

    @Deprecated
    public void close() {
        release();
    }

    public TurnBasedMatchBuffer getCompletedMatches() {
        return this.zzajY;
    }

    public InvitationBuffer getInvitations() {
        return this.zzajV;
    }

    public TurnBasedMatchBuffer getMyTurnMatches() {
        return this.zzajW;
    }

    public TurnBasedMatchBuffer getTheirTurnMatches() {
        return this.zzajX;
    }

    public boolean hasData() {
        if (this.zzajV != null && this.zzajV.getCount() > 0) {
            return true;
        }
        if (this.zzajW != null && this.zzajW.getCount() > 0) {
            return true;
        }
        if (this.zzajX == null || this.zzajX.getCount() <= 0) {
            return this.zzajY != null && this.zzajY.getCount() > 0;
        }
        return true;
    }

    public void release() {
        if (this.zzajV != null) {
            this.zzajV.release();
        }
        if (this.zzajW != null) {
            this.zzajW.release();
        }
        if (this.zzajX != null) {
            this.zzajX.release();
        }
        if (this.zzajY != null) {
            this.zzajY.release();
        }
    }
}

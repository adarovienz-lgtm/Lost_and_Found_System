/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lostandfoundsystem.models;

/**
 *
 * @author vienzadaro
 */
public class Claim {
    private int claimId;
    private String claimantName;
    private int itemId;
    private int processedBy;

    public Claim() {}

    public Claim(int claimId, String claimantName, int itemId, int processedBy) {
        this.claimId = claimId;
        this.claimantName = claimantName;
        this.itemId = itemId;
        this.processedBy = processedBy;
    }

    public Claim(String claimantName, int itemId, int processedBy) {
        this.claimantName = claimantName;
        this.itemId = itemId;
        this.processedBy = processedBy;
    }

    public int getClaimId() { return claimId; }
    public void setClaimId(int claimId) { this.claimId = claimId; }

    public String getClaimantName() { return claimantName; }
    public void setClaimantName(String claimantName) { this.claimantName = claimantName; }

    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }

    public int getProcessedBy() { return processedBy; }
    public void setProcessedBy(int processedBy) { this.processedBy = processedBy; }
}

package com.example.kreedascout.domain.usecase

import com.example.kreedascout.data.local.entity.AthleteEntity
import com.example.kreedascout.data.local.entity.TrialEntity

enum class MilestoneBadge(val badgeName: String, val description: String) {
    NONE("None", "Keep working hard!"),
    DISTRICT_LEVEL_READY("District Level Ready", "Outstanding speed for district trials!"),
    STATE_LEVEL_READY("State Level Ready", "Elite performance!")
}

object PerformanceCalculator {

    fun calculateTalentCurve(trials: List<TrialEntity>, eventName: String): Float {
        val relevantTrials = trials.filter { it.event == eventName }
        if (relevantTrials.size < 2) return 0f
        
        val last5Trials = relevantTrials.sortedBy { it.date }.takeLast(5)
        if (last5Trials.size < 2) return 0f

        val oldestTime = last5Trials.first().resultTimeSeconds
        val newestTime = last5Trials.last().resultTimeSeconds

        val improvement = oldestTime - newestTime
        return (improvement / oldestTime) * 100f
    }

    data class LeaderboardEntry(val athleteId: Int, val personalBest: Float)

    fun generateLeaderboard(trials: List<TrialEntity>, eventName: String): List<LeaderboardEntry> {
        return trials
            .filter { it.event == eventName }
            .groupBy { it.athleteId }
            .map { (athleteId, athleteTrials) ->
                val isTimeBasedEvent = eventName.contains("Sprint") || eventName.contains("Race")
                
                val personalBest = if (isTimeBasedEvent) {
                    athleteTrials.minOf { it.resultTimeSeconds }
                } else {
                    athleteTrials.maxOf { it.resultTimeSeconds }
                }
                LeaderboardEntry(athleteId, personalBest)
            }
            .sortedBy { entry -> 
                if (eventName.contains("Sprint") || eventName.contains("Race")) entry.personalBest else -entry.personalBest 
            }
    }

    fun evaluateSprintMilestone(timeSeconds: Float, eventName: String, age: Int): MilestoneBadge {
        if (!eventName.contains("100m Sprint")) return MilestoneBadge.NONE

        return when {
            timeSeconds <= 11.5f -> MilestoneBadge.STATE_LEVEL_READY
            timeSeconds <= 12.5f -> MilestoneBadge.DISTRICT_LEVEL_READY
            else -> MilestoneBadge.NONE
        }
    }
}

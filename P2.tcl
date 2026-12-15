set ns [new Simulator]

set tr [open out2.tr w]
$ns trace-all $tr

set nf [open out2.nam w]
$ns namtrace-all $nf

set n0 [$ns node]
set n1 [$ns node]
set n2 [$ns node]
set n3 [$ns node]
set n4 [$ns node]
set n5 [$ns node]

$ns duplex-link $n0 $n1 2Mb 10ms DropTail
$ns duplex-link $n0 $n2 2Mb 10ms DropTail
$ns duplex-link $n1 $n3 1Mb 10ms DropTail
$ns duplex-link $n2 $n4 1Mb 10ms DropTail
$ns duplex-link $n3 $n5 0.5Mb 20ms DropTail
$ns duplex-link $n4 $n5 0.5Mb 20ms DropTail

$ns queue-limit $n3 $n5 5
$ns queue-limit $n4 $n5 5

$ns rtproto DV

set ping0 [new Agent/Ping]
$ns attach-agent $n0 $ping0

set ping5 [new Agent/Ping]
$ns attach-agent $n5 $ping5

$ns connect $ping0 $ping5

set udp [new Agent/UDP]
$ns attach-agent $n0 $udp

set null [new Agent/Null]
$ns attach-agent $n5 $null

$ns connect $udp $null

set cbr [new Application/Traffic/CBR]
$cbr set packetSize_ 1000
$cbr set interval_ 0.005
$cbr attach-agent $udp

for {set i 1} {$i <= 8} {incr i} {
    $ns at [expr {1.0 + $i * 0.5}] "$ping0 send"
}

$ns at 1.0 "$cbr start"
$ns at 5.5 "$cbr stop"

proc finish {} {
    global ns tr nf
    $ns flush-trace
    close $tr
    close $nf
    exit 0
}

$ns at 6.0 "finish"
$ns run
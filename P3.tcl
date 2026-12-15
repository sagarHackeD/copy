set ns [new Simulator]

set tr [open exp3.tr w]
set nf [open exp3.nam w]

$ns trace-all $tr
$ns namtrace-all $nf

set n0 [$ns node]
set n1 [$ns node]
set n2 [$ns node]
set n3 [$ns node]
set n4 [$ns node]
set n5 [$ns node]

set lanNodes [list $n0 $n1 $n2 $n3 $n4 $n5]
$ns make-lan $lanNodes 1Mb 10ms LL Queue/DropTail Mac/802_3

set tcp0 [new Agent/TCP]
$tcp0 set packetSize_ 1000
$ns attach-agent $n0 $tcp0

set sink0 [new Agent/TCPSink]
$ns attach-agent $n4 $sink0
$ns connect $tcp0 $sink0

set ftp0 [new Application/FTP]
$ftp0 attach-agent $tcp0

set tcp1 [new Agent/TCP]
$tcp1 set packetSize_ 1000
$ns attach-agent $n1 $tcp1

set sink1 [new Agent/TCPSink]
$ns attach-agent $n5 $sink1
$ns connect $tcp1 $sink1

set ftp1 [new Application/FTP]
$ftp1 attach-agent $tcp1

set cwnd0 [open cwnd_n0_n4.tr w]
set cwnd1 [open cwnd_n1_n5.tr w]

proc recordCwnd {tcp file} {
    global ns
    set now [$ns now]
    set cwnd [$tcp set cwnd_]
    puts $file "$now $cwnd"
    $ns at [expr $now + 0.1] "recordCwnd $tcp $file"
}

$ns at 0.1 "recordCwnd $tcp0 $cwnd0"
$ns at 0.1 "recordCwnd $tcp1 $cwnd1"

$ns at 0.5 "$ftp0 start"
$ns at 1.0 "$ftp1 start"

$ns at 9.0 "$ftp0 stop"
$ns at 9.0 "$ftp1 stop"

proc finish {} {
    global ns tr nf cwnd0 cwnd1

    $ns flush-trace
    close $tr
    close $nf
    close $cwnd0
    close $cwnd1

    puts "Simulation completed successfully."
    puts "Trace files generated."
    exit 0
}

$ns at 10.0 "finish"

$ns run